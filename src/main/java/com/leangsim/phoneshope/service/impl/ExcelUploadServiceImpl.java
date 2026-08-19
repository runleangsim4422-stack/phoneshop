package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.dto.ImportResultDTO;
import com.leangsim.phoneshope.dto.ImportSuccessDTO;
import com.leangsim.phoneshope.dto.ProductImportDTO;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.exception.APIException;
import com.leangsim.phoneshope.service.ExcelUploadService;
import com.leangsim.phoneshope.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
public class ExcelUploadServiceImpl implements ExcelUploadService {

    private final ProductService productService;
    private final DataFormatter dataFormatter = new DataFormatter();

    @Override
    public ImportResultDTO uploadExcel(MultipartFile file) {

        ImportResultDTO result = new ImportResultDTO();

        try (
                InputStream inputStream = file.getInputStream();
                Workbook workbook = new XSSFWorkbook(inputStream)
        ) {

            Sheet sheet = workbook.getSheet("products");
            if (sheet == null) {
                sheet = workbook.getSheetAt(0);
            }

            int firstRow = sheet.getFirstRowNum();
            int lastRow = sheet.getLastRowNum();

            for (int i = firstRow + 1; i <= lastRow; i++) {

                Row row = sheet.getRow(i);

                if (isRowEmpty(row)) {
                    continue;
                }

                Cell cellModelId = row.getCell(0);
                if (isCellEmpty(cellModelId)) {
                    continue;
                }

                result.setTotalRows(result.getTotalRows() + 1);
                int excelRow = i + 1;

                Cell cellColorId = row.getCell(1);
                Cell cellImportPrice = row.getCell(2);
                Cell cellImportUnit = row.getCell(3);
                Cell cellImportDate = row.getCell(4);

                // 1. Validate Model Id
                Long modelId = parseLongCell(cellModelId);
                if (modelId == null) {
                    result.addError(excelRow, "Model Id", getCellAsString(cellModelId), "Invalid Model Id format");
                    continue;
                }

                // 2. Validate Color Id
                if (isCellEmpty(cellColorId)) {
                    result.addError(excelRow, "Color Id", "", "Color Id is required");
                    continue;
                }

                Long colorId = parseLongCell(cellColorId);
                if (colorId == null) {
                    result.addError(excelRow, "Color Id", getCellAsString(cellColorId), "Invalid Color Id format");
                    continue;
                }

                // 3. Validate Import Price
                if (isCellEmpty(cellImportPrice)) {
                    result.addError(excelRow, "Import Price", "", "Import Price is required");
                    continue;
                }

                BigDecimal importPrice = parseBigDecimalCell(cellImportPrice);
                if (importPrice == null) {
                    result.addError(excelRow, "Import Price", getCellAsString(cellImportPrice), "Invalid Import Price format");
                    continue;
                }

                if (importPrice.compareTo(BigDecimal.ZERO) <= 0) {
                    result.addError(excelRow, "Import Price", getCellAsString(cellImportPrice), "Import Price must be greater than 0");
                    continue;
                }

                // 4. Validate Import Unit
                if (isCellEmpty(cellImportUnit)) {
                    result.addError(excelRow, "Import Unit", "", "Import Unit is required");
                    continue;
                }

                Integer importUnit = parseIntegerCell(cellImportUnit);
                if (importUnit == null) {
                    result.addError(excelRow, "Import Unit", getCellAsString(cellImportUnit), "Invalid Import Unit or must be a whole number");
                    continue;
                }

                if (importUnit <= 0) {
                    result.addError(excelRow, "Import Unit", getCellAsString(cellImportUnit), "Import Unit must be greater than 0");
                    continue;
                }

                // 5. Validate Import Date
                if (isCellEmpty(cellImportDate)) {
                    result.addError(excelRow, "Import Date", "", "Import Date is required");
                    continue;
                }

                LocalDate importDate = parseDateCell(cellImportDate);
                if (importDate == null) {
                    result.addError(excelRow, "Import Date", getCellAsString(cellImportDate), "Invalid Date format or invalid calendar date");
                    continue;
                }

                // 6. Validate Product Exists
                Product product;
                try {
                    product = productService.getByModelIdAndColorId(modelId, colorId);
                } catch (APIException e) {
                    result.addError(excelRow, "Model Id / Color Id", "modelId=" + modelId + ", colorId=" + colorId, "Product not found for this Model Id and Color Id combination");
                    continue;
                }

                // 7. Save Product Import (Calls method in this class)
                try {
                    ProductImportDTO importDTO = new ProductImportDTO();
                    importDTO.setProductId(product.getId());
                    importDTO.setImportPrice(importPrice);
                    importDTO.setImportUnit(importUnit);
                    importDTO.setImportDate(importDate);

                    importProduct(importDTO);

                    // 8. Add Success Data
                    ImportSuccessDTO success = ImportSuccessDTO.builder()
                            .row(excelRow)
                            .productId(product.getId())
                            .modelId(modelId)
                            .colorId(colorId)
                            .importPrice(importPrice)
                            .importUnit(importUnit)
                            .importDate(importDate)
                            .build();

                    result.addSuccess(success);

                } catch (Exception e) {
                    result.addError(excelRow, "General", "", "Failed to save: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to read Excel file: " + e.getMessage(), e);
        }

        return result;
    }

    @Override
    public void importProduct(ProductImportDTO importDTO) {
        // TODO: សរសេរ logic រក្សាទុកទិន្នន័យ Import ចូល Database នៅទីនេះ (ឧទាហរណ៍ save ProductImport Entity)
    }

    // Helper Methods

    private boolean isRowEmpty(Row row) {
        if (row == null) return true;
        for (int c = row.getFirstCellNum(); c < row.getLastCellNum(); c++) {
            Cell cell = row.getCell(c);
            if (cell != null && cell.getCellType() != CellType.BLANK) return false;
        }
        return true;
    }

    private boolean isCellEmpty(Cell cell) {
        return cell == null || cell.getCellType() == CellType.BLANK || getCellAsString(cell).isBlank();
    }

    private String getCellAsString(Cell cell) {
        if (cell == null) return "";
        return dataFormatter.formatCellValue(cell).trim();
    }

    private Long parseLongCell(Cell cell) {
        try {
            String val = getCellAsString(cell).replace(".0", "");
            return Long.parseLong(val);
        } catch (Exception e) {
            return null;
        }
    }

    private BigDecimal parseBigDecimalCell(Cell cell) {
        try {
            String val = getCellAsString(cell).replace(",", "");
            return new BigDecimal(val);
        } catch (Exception e) {
            return null;
        }
    }

    private Integer parseIntegerCell(Cell cell) {
        try {
            String val = getCellAsString(cell);
            double d = Double.parseDouble(val);
            if (d % 1 != 0) return null;
            return (int) d;
        } catch (Exception e) {
            return null;
        }
    }

    private LocalDate parseDateCell(Cell cell) {
        if (cell == null) return null;

        try {
            if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {
                return cell.getLocalDateTimeCellValue().toLocalDate();
            }

            String dateStr = getCellAsString(cell);
            if (!dateStr.isBlank()) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("[d/M/yyyy][dd/MM/yyyy]");
                return LocalDate.parse(dateStr, formatter);
            }
        } catch (Exception e) {
            return null;
        }

        return null;
    }
}
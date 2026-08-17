package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.dto.ImportResultDTO;
import com.leangsim.phoneshope.dto.ProductImportDTO;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.entity.ProductImportHistory;
import com.leangsim.phoneshope.exception.APIException;
import com.leangsim.phoneshope.exception.ResourceNotFoundException;
import com.leangsim.phoneshope.repository.ProductImportHistoryRepository;
import com.leangsim.phoneshope.repository.ProductRepository;
import com.leangsim.phoneshope.service.ColorService;
import com.leangsim.phoneshope.service.ModelService;
import com.leangsim.phoneshope.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelService modelService;
    private final ColorService colorService;
    private final ProductImportHistoryRepository productImportHistoryRepository;

    @Override
    public Product create(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product getById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", id));
    }

    @Override
    public Product getByModelIdAndColorId(Long modelId, Long colorId) {
        return productRepository.findByModelIdAndColorId(modelId, colorId)
                .orElseThrow(() -> new APIException(HttpStatus.BAD_REQUEST,
                        "Product with modelId=%s and colorId=%s was not found".formatted(modelId, colorId)));
    }

    @Override
    public Page<Product> getProducts(Map<String, String> params) {
        int page = params.containsKey("page") ? Integer.parseInt(params.get("page")) : 0;
        int size = params.containsKey("size") ? Integer.parseInt(params.get("size")) : 10;
        Pageable pageable = PageRequest.of(page, size);

        if (params.containsKey("id")) {
            Long id = Long.parseLong(params.get("id"));
            Optional<Product> productOpt = productRepository.findById(id);
            List<Product> content = productOpt.map(Collections::singletonList)
                    .orElse(Collections.emptyList());
            return new PageImpl<>(content, pageable, content.size());
        }

        if (params.containsKey("name")) {
            return productRepository.findByNameContainingIgnoreCase(params.get("name"), pageable);
        }

        return productRepository.findAll(pageable);
    }

    @Override
    public void importProduct(ProductImportDTO importDTO) {
        Product product = getById(importDTO.getProductId());
        int unit = importDTO.getImportUnit() != null ? importDTO.getImportUnit() : 0;
        int current = product.getAvailableUnit() != null ? product.getAvailableUnit() : 0;
        product.setAvailableUnit(current + unit);
        productRepository.save(product);

        ProductImportHistory history = new ProductImportHistory();
        history.setProduct(product);
        history.setImportUnit(unit);
        history.setDateImport(LocalDateTime.now());
        history.setPricePerUnit(importDTO.getImportPrice());
        productImportHistoryRepository.save(history);
    }

    @Override
    public void setSalePrice(Long productId, BigDecimal price) {
        Product product = getById(productId);
        product.setSalePrice(price);
        productRepository.save(product);
    }

    @Override
    public void validateStock(Long productId, Integer numberOfUnit) {

    }

    @Override
    public ImportResultDTO uploadExcel(MultipartFile file) {
        ImportResultDTO result = new ImportResultDTO();

        try {
            Workbook workbook = new XSSFWorkbook(file.getInputStream());
            Sheet sheet = workbook.getSheet("products");
            if (sheet == null) {
                sheet = workbook.getSheetAt(0);
            }

            int firstRow = sheet.getFirstRowNum();
            int lastRow = sheet.getLastRowNum();

            for (int i = firstRow + 1; i <= lastRow; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell cellModelId = row.getCell(0);
                if (cellModelId == null) continue;

                result.setTotalRows(result.getTotalRows() + 1);
                int excelRow = i + 1;

                Cell cellColorId = row.getCell(1);
                Cell cellImportPrice = row.getCell(2);
                Cell cellImportUnit = row.getCell(3);

                // ===== Validate Model Id =====
                Long modelId;
                try {
                    modelId = cellModelId.getCellType() == CellType.STRING
                            ? Long.parseLong(cellModelId.getStringCellValue().trim())
                            : (long) cellModelId.getNumericCellValue();
                } catch (Exception e) {
                    result.addError(excelRow, "Model Id", getCellAsString(cellModelId), "Invalid Model Id format");
                    continue;
                }

                // ===== Validate Color Id =====
                Long colorId;
                try {
                    colorId = cellColorId == null ? null
                            : cellColorId.getCellType() == CellType.STRING
                              ? Long.parseLong(cellColorId.getStringCellValue().trim())
                              : (long) cellColorId.getNumericCellValue();
                    if (colorId == null) {
                        result.addError(excelRow, "Color Id", "", "Color Id is required");
                        continue;
                    }
                } catch (Exception e) {
                    result.addError(excelRow, "Color Id", getCellAsString(cellColorId), "Invalid Color Id format");
                    continue;
                }

                // ===== Validate Import Price =====
                BigDecimal importPrice;
                try {
                    importPrice = BigDecimal.valueOf(cellImportPrice.getNumericCellValue());
                    if (importPrice.compareTo(BigDecimal.ZERO) <= 0) {
                        result.addError(excelRow, "Import Price", getCellAsString(cellImportPrice), "Import Price must be greater than 0");
                        continue;
                    }
                } catch (Exception e) {
                    result.addError(excelRow, "Import Price", getCellAsString(cellImportPrice), "Invalid Import Price format");
                    continue;
                }

                // ===== Validate Import Unit =====
                Integer importUnit;
                try {
                    importUnit = (int) cellImportUnit.getNumericCellValue();
                    if (importUnit <= 0) {
                        result.addError(excelRow, "Import Unit", getCellAsString(cellImportUnit), "Import Unit must be greater than 0");
                        continue;
                    }
                } catch (Exception e) {
                    result.addError(excelRow, "Import Unit", getCellAsString(cellImportUnit), "Invalid Import Unit format");
                    continue;
                }

                // ===== Validate Product exists =====
                Product product;
                try {
                    product = getByModelIdAndColorId(modelId, colorId);
                } catch (APIException e) {
                    result.addError(excelRow, "Model Id / Color Id",
                            "modelId=" + modelId + ", colorId=" + colorId,
                            "Product not found for this Model Id and Color Id combination");
                    continue;
                }

                // ===== Save =====
                try {
                    ProductImportDTO importDTO = new ProductImportDTO();
                    importDTO.setProductId(product.getId());
                    importDTO.setImportPrice(importPrice);
                    importDTO.setImportUnit(importUnit);

                    importProduct(importDTO);
                    result.addSuccess();
                } catch (Exception e) {
                    result.addError(excelRow, "General", "", "Failed to save: " + e.getMessage());
                }
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read Excel file: " + e.getMessage());
        }

        return result;
    }

    private String getCellAsString(Cell cell) {
        if (cell == null) return "";
        try {
            return switch (cell.getCellType()) {
                case STRING -> cell.getStringCellValue();
                case NUMERIC -> String.valueOf(cell.getNumericCellValue());
                default -> cell.toString();
            };
        } catch (Exception e) {
            return "N/A";
        }
    }
}
package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.dto.ImportResultDTO;
import com.leangsim.phoneshope.dto.ImportSuccessDTO;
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
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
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
        history.setDateImport(LocalDate.now());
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
package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.ImportResultDTO;
import com.leangsim.phoneshope.dto.PageDTO;
import com.leangsim.phoneshope.dto.PriceDTO;
import com.leangsim.phoneshope.dto.ProductDTO;
import com.leangsim.phoneshope.dto.ProductImportDTO;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.mapper.ProductMapper;
import com.leangsim.phoneshope.service.ColorService;
import com.leangsim.phoneshope.service.ExcelUploadService;
import com.leangsim.phoneshope.service.ModelService;
import com.leangsim.phoneshope.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("products")
public class ProductController {

    private final ProductMapper productMapper;
    private final ProductService productService;
    private final ModelService modelService;
    private final ColorService colorService;
    private final ExcelUploadService excelUploadService;

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO productDTO) {
        Product product = productMapper.toProduct(productDTO);

        if (productDTO.getModelId() != null) {
            product.setModel(modelService.getById(productDTO.getModelId()));
        }

        if (productDTO.getColorId() != null) {
            product.setColor(colorService.getById(productDTO.getColorId()));
        }

        product = productService.create(product);
        return ResponseEntity.ok(productMapper.toProductDTO(product));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SALE', 'USER')")
    @GetMapping
    public ResponseEntity<PageDTO> getProducts(@RequestParam(required = false) Map<String, String> params) {
        Page<Product> page = productService.getProducts(params);
        return ResponseEntity.ok(new PageDTO(page));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SALE', 'USER')")
    @GetMapping("{id}")
    public ResponseEntity<ProductDTO> getById(@PathVariable Long id) {
        Product product = productService.getById(id);
        return ResponseEntity.ok(productMapper.toProductDTO(product));
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping("import")
    public ResponseEntity<String> importProduct(@Valid @RequestBody ProductImportDTO importDTO) {
        productService.importProduct(importDTO);
        return ResponseEntity.ok("Import success");
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping("{productId}/setSalePrice")
    public ResponseEntity<String> setSalePrice(@PathVariable Long productId, @RequestBody PriceDTO priceDTO) {
        productService.setSalePrice(productId, priceDTO.getPrice());
        return ResponseEntity.ok("Set Sale Price success");
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping(value = "upload-excel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ImportResultDTO> uploadExcel(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            ImportResultDTO emptyResult = new ImportResultDTO();
            emptyResult.addError(0, "File", "", "Uploaded file is empty or missing");
            return ResponseEntity.badRequest().body(emptyResult);
        }

        ImportResultDTO result = excelUploadService.uploadExcel(file);
        return ResponseEntity.ok(result);
    }
}
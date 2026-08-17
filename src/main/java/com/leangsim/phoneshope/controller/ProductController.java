package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.ImportResultDTO;
import com.leangsim.phoneshope.dto.PageDTO;
import com.leangsim.phoneshope.dto.PriceDTO;
import com.leangsim.phoneshope.dto.ProductDTO;
import com.leangsim.phoneshope.dto.ProductImportDTO;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.mapper.ProductMapper;
import com.leangsim.phoneshope.service.ColorService;
import com.leangsim.phoneshope.service.ModelService;
import com.leangsim.phoneshope.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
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

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ProductDTO productDTO) {
        Product product = productMapper.toProduct(productDTO);

        if (productDTO.getModelId() != null) {
            // Integer → Long (បើ ModelService.getById ទាមទារ Long)
            product.setModel(modelService.getById(productDTO.getModelId().longValue()));
            // បើ ModelService នៅ Integer ប្រើ:
            // product.setModel(modelService.getById(productDTO.getModelId()));
        }

        if (productDTO.getColorId() != null) {
            product.setColor(colorService.getById(productDTO.getColorId().longValue()));
            // បើ ColorService នៅ Integer:
            // product.setColor(colorService.getById(productDTO.getColorId()));
        }

        product = productService.create(product);
        return ResponseEntity.ok(productMapper.toProductDTO(product));
    }

    @GetMapping
    public ResponseEntity<?> getProducts(@RequestParam(required = false) Map<String, String> params) {
        Page<Product> page = productService.getProducts(params);
        PageDTO pageDTO = new PageDTO(page);
        return ResponseEntity.ok(pageDTO);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Product product = productService.getById(id);
        return ResponseEntity.ok(productMapper.toProductDTO(product));
    }

    @PostMapping("import")
    public ResponseEntity<?> importProduct (@Valid @RequestBody ProductImportDTO importDTO) {
        productService.importProduct(importDTO);
        return ResponseEntity.ok("Import success");
    }


    @PostMapping("{productId}/setSalePrice")
    public ResponseEntity<?> setSalePrice(@PathVariable Long productId, @RequestBody PriceDTO priceDTO){
        productService.setSalePrice(productId,priceDTO.getPrice());
        return ResponseEntity.ok("Set Sale Price success");
    }

    @PostMapping("upload-excel")
    public ResponseEntity<?> uploadExcel(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("File is empty");
        }
        ImportResultDTO result = productService.uploadExcel(file);
        return ResponseEntity.ok(result);
    }
        /*if (file.isEmpty()) {
            return ResponseEntity.ok().body("File is empty");
        }

        List<ProductExcelDTO> products = excelReaderService.readProductExcel(file);
        productService.uploadProducts(products);
        return ResponseEntity.ok("Uploaded " + products.size() + " products successfully");
         */




}
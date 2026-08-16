package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.dto.ProductImportDTO;
import com.leangsim.phoneshope.entity.Product;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.Map;

public interface ProductService {
    Product create(Product product);

    Product getById(Long id);                    // ← បន្ថែម

    Page<Product> getProducts(Map<String, String> params);

    void importProduct(ProductImportDTO importDTO);

    void setSalePrice(Long productId, BigDecimal price);

    void validateStock(Long productId,Integer numberOfUnit);
}
package com.leangsim.phoneshope.util;

import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.entity.ProductImportHistory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ReportTestHelper {

    private static Product product1 = Product.builder()
            .id(1L)
            .name("Iphone 15 pro")
            .build();
    private static Product product2 = Product.builder()
            .id(2L)
            .name("Iphone 16 pro")
            .build();

    private static Product product3 = Product.builder()
            .id(3L)
            .name("Samsung galaxy S23")
            .build();

    public static List<ProductImportHistory> getProductImportHistory() {

        ProductImportHistory history1 = ProductImportHistory.builder()
                .product(product1)
                .importUnit(10)
                .pricePerUnit(BigDecimal.valueOf(1300))
                .dateImport(LocalDate.of(2026, 4, 12))
                .build();

        ProductImportHistory history2 = ProductImportHistory.builder()
                .product(product2)
                .importUnit(15)
                .pricePerUnit(BigDecimal.valueOf(1200))
                .dateImport(LocalDate.of(2026, 8, 22))
                .build();

        ProductImportHistory history3 = ProductImportHistory.builder()
                .product(product1)
                .importUnit(5)
                .pricePerUnit(BigDecimal.valueOf(1300))
                .dateImport(LocalDate.of(2026, 9, 23))
                .build();

        return List.of(history1, history2, history3);
    }
}
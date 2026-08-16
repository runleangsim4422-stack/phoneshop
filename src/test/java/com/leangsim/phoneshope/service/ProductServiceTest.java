package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.exception.ResourceNotFoundException;
import com.leangsim.phoneshope.repository.ProductImportHistoryRepository;
import com.leangsim.phoneshope.repository.ProductRepository;
import com.leangsim.phoneshope.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ModelService modelService;

    @Mock
    private ColorService colorService;

    @Mock
    private ProductImportHistoryRepository productImportHistoryRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    public void testSetSalePrice_success() {
        // Given
        Long productId = 2L;
        BigDecimal newPrice = new BigDecimal("1400.00");

        Product existingProduct = new Product();
        existingProduct.setId(productId);
        existingProduct.setSalePrice(new BigDecimal("1000.00"));

        // When
        when(productRepository.findById(productId)).thenReturn(Optional.of(existingProduct));
        when(productRepository.save(any(Product.class))).thenReturn(existingProduct);

        productService.setSalePrice(productId, newPrice);

        // Then
        assertEquals(newPrice, existingProduct.getSalePrice());
        verify(productRepository, times(1)).findById(productId);
        verify(productRepository, times(1)).save(existingProduct);
    }

    @Test
    public void testSetSalePrice_productNotFound() {
        // Given
        Long productId = 999L;
        BigDecimal newPrice = new BigDecimal("1400.00");

        // When
        when(productRepository.findById(productId)).thenReturn(Optional.empty());

        // Then
        assertThrows(ResourceNotFoundException.class, () -> {
            productService.setSalePrice(productId, newPrice);
        });

        verify(productRepository, never()).save(any(Product.class));
    }
}
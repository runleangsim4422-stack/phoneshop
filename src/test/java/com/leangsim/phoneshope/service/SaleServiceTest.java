package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.dto.ProductSoldDTO;
import com.leangsim.phoneshope.dto.SaleDTO;
import com.leangsim.phoneshope.dto.SaleResponseDTO;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.entity.Sale;
import com.leangsim.phoneshope.entity.SaleDetail;
import com.leangsim.phoneshope.exception.APIException;
import com.leangsim.phoneshope.repository.ProductRepository;
import com.leangsim.phoneshope.repository.SaleDetailRepository;
import com.leangsim.phoneshope.repository.SaleRepository;
import com.leangsim.phoneshope.service.impl.SaleServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SaleServiceTest {

    @Mock
    private ProductService productService;

    @Mock
    private ProductRepository productRepository;

    @Mock
    private SaleRepository saleRepository;

    @Mock
    private SaleDetailRepository saleDetailRepository;

    @InjectMocks
    private SaleServiceImpl saleService;

    @Test
    public void testSell_success() {
        Long productId = 1L;
        Product product = new Product();
        product.setId(productId);
        product.setName("iPhone 15");
        product.setAvailableUnit(10);

        ProductSoldDTO productSoldDTO = new ProductSoldDTO();
        productSoldDTO.setProductId(productId);
        productSoldDTO.setNumberOfUnit(2);

        SaleDTO saleDTO = new SaleDTO();
        saleDTO.setSaleDate(LocalDate.now());
        saleDTO.setProducts(List.of(productSoldDTO));

        Sale savedSale = new Sale();
        savedSale.setId(1L);

        when(productService.getById(productId)).thenReturn(product);
        when(productRepository.findAllById(List.of(productId))).thenReturn(List.of(product));
        when(saleRepository.save(any(Sale.class))).thenReturn(savedSale);
        when(productRepository.getReferenceById(productId)).thenReturn(product);
        when(productRepository.findById(productId)).thenReturn(Optional.of(product));

        saleService.sell(saleDTO);

        assertEquals(8, product.getAvailableUnit());
        verify(saleRepository, times(1)).save(any(Sale.class));
        verify(saleDetailRepository, times(1)).saveAll(anyList());
        verify(productRepository, times(1)).save(product);
    }

    @Test
    public void testSell_insufficientStock_throwsException() {
        Long productId = 1L;
        Product product = new Product();
        product.setId(productId);
        product.setName("iPhone 15");
        product.setAvailableUnit(1);

        ProductSoldDTO productSoldDTO = new ProductSoldDTO();
        productSoldDTO.setProductId(productId);
        productSoldDTO.setNumberOfUnit(5);

        SaleDTO saleDTO = new SaleDTO();
        saleDTO.setSaleDate(LocalDate.now());
        saleDTO.setProducts(List.of(productSoldDTO));

        when(productService.getById(productId)).thenReturn(product);
        when(productRepository.findAllById(List.of(productId))).thenReturn(List.of(product));

        APIException exception = assertThrows(APIException.class, () -> saleService.sell(saleDTO));
        assertTrue(exception.getMessage().contains("not enough in stock"));

        verify(saleRepository, never()).save(any(Sale.class));
    }

    @Test
    public void testGetById_found() {
        Long saleId = 1L;
        Long productId = 1L;

        Product product = new Product();
        product.setId(productId);
        product.setName("iPhone 15");

        SaleDetail detail = new SaleDetail();
        detail.setProduct(product);
        detail.setUnit(2);

        Sale sale = new Sale();
        sale.setId(saleId);
        sale.setSoldDate(LocalDate.now());
        sale.setSaleDetails(List.of(detail));

        when(saleRepository.findById(saleId)).thenReturn(Optional.of(sale));

        SaleResponseDTO result = saleService.getById(saleId);

        assertEquals(saleId, result.getId());
        assertEquals(1, result.getSaleDetails().size());
        assertEquals(productId, result.getSaleDetails().get(0).getProductId());
        assertEquals("iPhone 15", result.getSaleDetails().get(0).getProductName());
        assertEquals(2, result.getSaleDetails().get(0).getUnit());
    }

    @Test
    public void testGetById_notFound_throwsException() {
        Long saleId = 999L;

        when(saleRepository.findById(saleId)).thenReturn(Optional.empty());

        APIException exception = assertThrows(APIException.class, () -> saleService.getById(saleId));
        assertTrue(exception.getMessage().contains("Sale not found"));
    }

    @Test
    public void testGetAll() {
        Product product = new Product();
        product.setId(1L);
        product.setName("iPhone 15");

        SaleDetail detail = new SaleDetail();
        detail.setProduct(product);
        detail.setUnit(1);

        Sale sale1 = new Sale();
        sale1.setId(1L);
        sale1.setSoldDate(LocalDate.now());
        sale1.setSaleDetails(List.of(detail));

        Sale sale2 = new Sale();
        sale2.setId(2L);
        sale2.setSoldDate(LocalDate.now());
        sale2.setSaleDetails(List.of(detail));

        when(saleRepository.findAll()).thenReturn(List.of(sale1, sale2));

        List<SaleResponseDTO> result = saleService.getAll();

        assertEquals(2, result.size());
        verify(saleRepository, times(1)).findAll();
    }
}
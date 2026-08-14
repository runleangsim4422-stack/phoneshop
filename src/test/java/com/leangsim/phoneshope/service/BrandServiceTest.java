package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.entity.Brand;
import com.leangsim.phoneshope.exception.ResourceNotFoundException;
import com.leangsim.phoneshope.repository.BrandRepository;
import com.leangsim.phoneshope.service.impl.BrandServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BrandServiceTest {

    @Mock
    private BrandRepository brandRepository;

    private BrandService brandService;

    @BeforeEach
    public void setUp() {
        brandService = new BrandServiceImpl(brandRepository);
    }

    @Test
    public void testCreate() {
        // Given
        Brand brand = new Brand();
        brand.setName("Apple");

        // When
        brandService.create(brand);

        // Then
        verify(brandRepository, times(1)).save(brand);
    }

    @Test
    public void testGetById() {
        // Given
        Brand brand = new Brand();
        brand.setName("Apple");
        brand.setId(1L);

        // When
        when(brandRepository.findById(1L)).thenReturn(Optional.of(brand));
        Brand brandReturn = brandService.getById(1L);

        // Then
        assertEquals(1L, brandReturn.getId());
        assertEquals("Apple", brandReturn.getName());
    }

    @Test
    public void testGetByIdThrow() {
        // Given
        when(brandRepository.findById(2L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> brandService.getById(2L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Brand not found with id: 2");
    }
}
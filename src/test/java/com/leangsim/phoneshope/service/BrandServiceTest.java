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

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)   // <-- សំខាន់! ខ្វះបន្ទាត់នេះ
public class BrandServiceTest {

    @Mock
    private BrandRepository brandRepository;

    private BrandService brandService;   // <-- ត្រូវមាន @InjectMocks

    @BeforeEach
    public void setUp(){
        brandService = new BrandServiceImpl(brandRepository);
    }

    /*
    @Test
    public void testCreate() {
        // Given
        Brand brand = new Brand();
        brand.setId(1);
        brand.setName("Apple");

        // When
        when(brandRepository.save(any(Brand.class))).thenReturn(brand);
        Brand brandReturn = brandService.create(brand);

        // Then
        assertEquals(1, brandReturn.getId());
        assertEquals("Apple", brandReturn.getName());



    }
     */

    @Test
    public void testCreate(){
        //Given
        Brand brand = new Brand();
        brand.setName("Apple");
        //When
        brandService.create(brand);
        //Then
        verify(brandRepository,times(1)).save(brand);
    }

    @Test
    public void testGetById(){
        //Given
        Brand brand = new Brand();
        brand.setName("Apple");
        brand.setId(1);

        //When
        when(brandRepository.findById(1)).thenReturn(Optional.of(brand));
        Brand brandReturn = brandService.getById(1);

        //Then
        assertEquals(1, brandReturn.getId());
        assertEquals("Apple", brandReturn.getName());   // ✅ កែហើយ
    }

    @Test
    public void testGetByIdThrow(){
        //Given


        //When
        when(brandRepository.findById(2)).thenReturn(Optional.empty());
        //Then
        assertThatThrownBy(() -> brandService.getById(2))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("Brand With id = 2 not found");
                //.hasMessageEndingWith("not found");

    }
}

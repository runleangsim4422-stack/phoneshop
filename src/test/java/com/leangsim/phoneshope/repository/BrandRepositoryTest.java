package com.leangsim.phoneshope.repository;

import com.leangsim.phoneshope.entity.Brand;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataJpaTest
@ActiveProfiles("test")
public class BrandRepositoryTest {

    @Autowired
    private BrandRepository brandRepository;

    @Test
    public void testFindByNameLike() {
        //Given
        Brand brand1 = new Brand();
        brand1.setName("Apple");
        brandRepository.save(brand1);

        Brand brand2 = new Brand();
        brand2.setName("Samsung");
        brandRepository.save(brand2);

        //When
        List<Brand> brands = brandRepository.findByNameLike("%App%");

        //Then
        assertEquals(1, brands.size());
        assertEquals("Apple", brands.get(0).getName());
    }
}

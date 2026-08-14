package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.entity.Brand;
import org.springframework.data.domain.Page;

import java.util.Map;

public interface BrandService {
    Brand create(Brand brand);
    Brand getById(Long id);
    Brand update(Long id, Brand brandUpdate);
    Page<Brand> getBrands(Map<String, String> params);
}
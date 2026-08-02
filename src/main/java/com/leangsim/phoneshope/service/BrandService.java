package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.entity.Brand;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Map;

public interface BrandService {
    Brand create(Brand brand);
    Brand getById(Integer id);
    Brand update(Integer id, Brand brandUpdate);
    Page<Brand> getBrands(Map<String, String> params);
}
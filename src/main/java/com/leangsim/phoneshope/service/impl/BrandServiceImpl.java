package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.repository.BrandRepository;
import com.leangsim.phoneshope.service.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.leangsim.phoneshope.entity.Brand;

@Service
public class BrandServiceImpl implements BrandService {
    @Autowired
    private BrandRepository brandRepository;

    @Override
    public Brand create(Brand brand) {
        return brandRepository.save(brand);
    }
}

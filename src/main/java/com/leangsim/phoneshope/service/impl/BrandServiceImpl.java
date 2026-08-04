package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.entity.Brand;
import com.leangsim.phoneshope.exception.ResourceNotFoundException;
import com.leangsim.phoneshope.repository.BrandRepository;
import com.leangsim.phoneshope.service.BrandService;
import com.leangsim.phoneshope.service.util.PageUtil;
import com.leangsim.phoneshope.spec.BrandFilter;
import com.leangsim.phoneshope.spec.BrandSpec;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;

    public BrandServiceImpl(BrandRepository brandRepository) {
        this.brandRepository = brandRepository;
    }

    @Override
    public Brand create(Brand brand) {
        return brandRepository.save(brand);
    }

    @Override
    public Brand getById(Integer id) {
        return brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brand", id));
    }

    @Override
    public Brand update(Integer id, @NonNull Brand brandUpdate) {
        Brand brand = getById(id);
        brand.setName(brandUpdate.getName());
        return brandRepository.save(brand);
    }

    @Override
    public Page<Brand> getBrands(Map<String, String> params) {
        BrandFilter brandFilter = new BrandFilter();

        if (params.containsKey("name")) {
            String name = params.get("name");
            if (name != null && !name.isBlank()) {
                brandFilter.setName(name);
            }
        }

        if (params.containsKey("id")) {
            String idParam = params.get("id");
            if (idParam != null && !idParam.isBlank()) {
                try {
                    brandFilter.setId(Integer.parseInt(idParam));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid id parameter: " + idParam);
                }
            }
        }

        //@TOO add to a function for pageable
        int pageLimit = PageUtil.DEFAULT_PAGE_LIMIT;
        if(params.containsKey(PageUtil.PAGE_LIMIT)){
            pageLimit = Integer.parseInt(params.get(PageUtil.PAGE_LIMIT));
        }

        int pageNumber = PageUtil.DEFAULT_PAGE_NUMBER;
        if(params.containsKey(PageUtil.PAGE_NUMBER)){
            pageNumber = Integer.parseInt(params.get(PageUtil.PAGE_NUMBER));
        }

        BrandSpec brandSpec = new BrandSpec(brandFilter);

        Pageable pageable = PageUtil.getPageable(pageNumber,pageLimit);

        Page<Brand> page = brandRepository.findAll(brandSpec,pageable);

        return page;
    }

    Pageable getPageable() {
        return PageRequest.of(0, 10);
    }
}
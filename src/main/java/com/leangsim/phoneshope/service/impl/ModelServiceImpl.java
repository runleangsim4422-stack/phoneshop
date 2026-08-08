package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.entity.Brand;
import com.leangsim.phoneshope.entity.Model;
import com.leangsim.phoneshope.exception.ResourceNotFoundException;
import com.leangsim.phoneshope.repository.ModelRepository;
import com.leangsim.phoneshope.service.BrandService;
import com.leangsim.phoneshope.service.ModelService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ModelServiceImpl implements ModelService {

    private final ModelRepository modelRepository;
    private final BrandService brandService;          // ← ប្រើ BrandService ជំនួស BrandRepository

    @Override
    public Model save(Model model) {
        return modelRepository.save(model);
    }

    @Override
    public Model getById(Integer id) {
        return modelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Model", id));
    }

    @Override
    public List<Model> getAll() {
        return modelRepository.findAll();
    }

    @Override
    public List<Model> getByBrandId(Integer brandId) {
        return modelRepository.findByBrandId(brandId);
    }

    @Override
    public Model update(Integer id, Model modelUpdate) {
        Model model = getById(id);
        model.setName(modelUpdate.getName());

        if (modelUpdate.getBrand() != null && modelUpdate.getBrand().getId() != null) {
            Brand brand = brandService.getById(modelUpdate.getBrand().getId());  // ← ប្រើ brandService
            model.setBrand(brand);
        }

        return modelRepository.save(model);
    }
}
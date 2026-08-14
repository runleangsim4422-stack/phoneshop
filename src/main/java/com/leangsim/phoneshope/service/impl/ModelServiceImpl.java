package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.entity.Model;
import com.leangsim.phoneshope.exception.ResourceNotFoundException;
import com.leangsim.phoneshope.repository.ModelRepository;
import com.leangsim.phoneshope.service.ModelService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModelServiceImpl implements ModelService {

    private final ModelRepository modelRepository;

    public ModelServiceImpl(ModelRepository modelRepository) {
        this.modelRepository = modelRepository;
    }

    @Override
    public Model save(Model model) {
        return modelRepository.save(model);
    }

    @Override
    public List<Model> getAll() {
        return modelRepository.findAll();
    }

    @Override
    public Model getById(Long id) {
        return modelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Model", id));
    }

    @Override
    public List<Model> getByBrandId(Long brandId) {
        return modelRepository.findByBrandId(brandId);
    }

    @Override
    public Model update(Long id, Model modelUpdate) {
        Model model = getById(id);
        model.setName(modelUpdate.getName());

        if (modelUpdate.getBrand() != null) {
            model.setBrand(modelUpdate.getBrand());
        }

        return modelRepository.save(model);
    }
}
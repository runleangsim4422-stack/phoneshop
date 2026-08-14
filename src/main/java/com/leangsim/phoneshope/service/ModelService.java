package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.entity.Model;
import java.util.List;

public interface ModelService {
    Model save(Model model);
    List<Model> getAll();
    Model getById(Long id);
    List<Model> getByBrandId(Long brandId);
    Model update(Long id, Model modelUpdate);
}
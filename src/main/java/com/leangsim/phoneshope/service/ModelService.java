package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.entity.Model;
import java.util.List;

public interface ModelService {
    Model save(Model model);
    Model getById(Integer id);
    List<Model> getAll();
    List<Model> getByBrandId(Integer brandId);
    Model update(Integer id, Model modelUpdate);
}
package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.ModelDTO;
import com.leangsim.phoneshope.entity.Brand;
import com.leangsim.phoneshope.entity.Model;
import com.leangsim.phoneshope.service.BrandService;
import com.leangsim.phoneshope.service.ModelService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("models")
public class ModelController {

    private final ModelService modelService;
    private final BrandService brandService;

    public ModelController(ModelService modelService, BrandService brandService) {
        this.modelService = modelService;
        this.brandService = brandService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ModelDTO modelDTO) {
        Model model = new Model();
        model.setName(modelDTO.getName());

        if (modelDTO.getBrandId() != null) {
            Brand brand = brandService.getById(modelDTO.getBrandId());
            model.setBrand(brand);
        }

        Model saved = modelService.save(model);
        return ResponseEntity.ok(toDTO(saved));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Model> models = modelService.getAll();
        return ResponseEntity.ok(models.stream().map(this::toDTO).toList());
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Integer id) {
        Model model = modelService.getById(id);
        return ResponseEntity.ok(toDTO(model));
    }

    @GetMapping("brand/{brandId}")
    public ResponseEntity<?> getByBrand(@PathVariable Integer brandId) {
        List<Model> models = modelService.getByBrandId(brandId);
        return ResponseEntity.ok(models.stream().map(this::toDTO).toList());
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody @NonNull ModelDTO modelDTO) {
        Model modelUpdate = new Model();
        modelUpdate.setName(modelDTO.getName());

        if (modelDTO.getBrandId() != null) {
            Brand brand = new Brand();
            brand.setId(modelDTO.getBrandId());
            modelUpdate.setBrand(brand);
        }

        Model updated = modelService.update(id, modelUpdate);
        return ResponseEntity.ok(toDTO(updated));
    }

    // Helper method
    private ModelDTO toDTO(Model model) {
        ModelDTO dto = new ModelDTO();
        dto.setId(model.getId());
        dto.setName(model.getName());
        if (model.getBrand() != null) {
            dto.setBrandId(model.getBrand().getId());
        }
        return dto;
    }
}
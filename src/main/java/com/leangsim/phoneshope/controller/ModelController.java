package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.ModelDTO;
import com.leangsim.phoneshope.entity.Brand;
import com.leangsim.phoneshope.entity.Model;
import com.leangsim.phoneshope.service.BrandService;
import com.leangsim.phoneshope.service.ModelService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/models")
public class ModelController {

    private final ModelService modelService;
    private final BrandService brandService;

    public ModelController(ModelService modelService, BrandService brandService) {
        this.modelService = modelService;
        this.brandService = brandService;
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody ModelDTO modelDTO) {
        Model model = new Model();
        model.setName(modelDTO.getName());

        if (modelDTO.getBrandId() != null) {
            Brand brand = brandService.getById(modelDTO.getBrandId());
            model.setBrand(brand);
        }

        Model saved = modelService.save(model);
        return ResponseEntity.ok(toDTO(saved));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SALE', 'USER')")
    @GetMapping
    public ResponseEntity<?> getAll() {
        List<Model> models = modelService.getAll();
        return ResponseEntity.ok(models.stream().map(this::toDTO).toList());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SALE', 'USER')")
    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {          // ← Long
        Model model = modelService.getById(id);
        return ResponseEntity.ok(toDTO(model));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SALE', 'USER')")
    @GetMapping("brand/{brandId}")
    public ResponseEntity<?> getByBrand(@PathVariable Long brandId) {  // ← Long
        List<Model> models = modelService.getByBrandId(brandId);
        return ResponseEntity.ok(models.stream().map(this::toDTO).toList());
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @PutMapping("{id}")
    public ResponseEntity<?> update(@Valid @PathVariable Long id,             // ← Long
                                    @RequestBody ModelDTO modelDTO) {
        Model modelUpdate = new Model();
        modelUpdate.setName(modelDTO.getName());

        if (modelDTO.getBrandId() != null) {
            Brand brand = brandService.getById(modelDTO.getBrandId());
            modelUpdate.setBrand(brand);
        }

        Model updated = modelService.update(id, modelUpdate);
        return ResponseEntity.ok(toDTO(updated));
    }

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
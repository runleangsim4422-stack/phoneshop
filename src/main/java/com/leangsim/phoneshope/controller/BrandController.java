package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.BrandDTO;
import com.leangsim.phoneshope.dto.PageDTO;
import com.leangsim.phoneshope.entity.Brand;
import com.leangsim.phoneshope.entity.Model;
import com.leangsim.phoneshope.mapper.BrandMapper;
import com.leangsim.phoneshope.service.BrandService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

//@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/brands")
public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO) {
        Brand brand = BrandMapper.INSTANCE.toBrand(brandDTO);
        brand = brandService.create(brand);
        return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
    }

    // GET /brands            -> all
    // GET /brands?name=O     -> filtered
    // GET /brands?id=3       -> filtered
    @GetMapping
    public ResponseEntity<?> getBrands(@RequestParam(required = false) Map<String, String> params) {
        Page<Brand> page = brandService.getBrands(params);

        PageDTO pageDTO = new PageDTO(page);
       /* List<BrandDTO> brandDTOs = brandService.getBrands(params)
                .stream()
                .map(BrandMapper.INSTANCE::toBrandDTO)
                .collect(Collectors.toList());
                */

        return ResponseEntity.ok(pageDTO);
    }


    @GetMapping("{id}")
    public ResponseEntity<?> getOneBrands(@PathVariable("id") Integer brandId) {
        Brand brand = brandService.getById(brandId);
        return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(brand));
    }

    @PutMapping("{id}")
    public ResponseEntity<?> update(@PathVariable("id") Integer brandId, @RequestBody BrandDTO brandDTO) {
        Brand brand = BrandMapper.INSTANCE.toBrand(brandDTO);
        Brand updatedBrand = brandService.update(brandId, brand);
        return ResponseEntity.ok(BrandMapper.INSTANCE.toBrandDTO(updatedBrand));
    }
}
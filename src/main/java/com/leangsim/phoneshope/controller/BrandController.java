package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.BrandDTO;
import com.leangsim.phoneshope.entity.Brand;
import com.leangsim.phoneshope.service.BrandService;
import com.leangsim.phoneshope.service.util.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("brands")
public class BrandController {

    @Autowired
    private BrandService brandService;

    @RequestMapping(method = RequestMethod.POST)
    public ResponseEntity<?> create(@RequestBody BrandDTO brandDTO){
        Brand brand = Mapper.toBrank(brandDTO);
        brand = brandService.create(brand);

        return ResponseEntity.ok(Mapper.toBrandDTO(brand));
    }
}

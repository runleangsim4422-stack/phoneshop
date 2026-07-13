package com.leangsim.phoneshope.service.util;

import com.leangsim.phoneshope.dto.BrandDTO;
import com.leangsim.phoneshope.entity.Brand;

public class Mapper {

    public static Brand toBrank(BrandDTO dto){
        Brand brand = new Brand();
        brand.setId(dto.getId());
        brand.setName(dto.getName());
       return brand;
    }

    public static BrandDTO toBrandDTO(Brand brand){
        BrandDTO brandDTO = new BrandDTO();
        brandDTO.setName(brand.getName());
        return brandDTO;
    }
}

package com.leangsim.phoneshope.mapper;


import com.leangsim.phoneshope.dto.BrandDTO;
import com.leangsim.phoneshope.entity.Brand;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface BrandMapper {

    BrandMapper INSTANCE = Mappers.getMapper(BrandMapper.class);

    //@Mapping(target = "version", source = "vs")
    Brand toBrand(BrandDTO dto);

    BrandDTO toBrandDTO(Brand entity);

}

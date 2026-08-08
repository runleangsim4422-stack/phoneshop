package com.leangsim.phoneshope.mapper;

import com.leangsim.phoneshope.dto.ModelDTO;
import com.leangsim.phoneshope.entity.Model;
import com.leangsim.phoneshope.service.BrandService;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper( componentModel = "spring",uses = {BrandService.class})
public interface ModelMapper {
    ModelMapper INSTANCE = Mappers.getMapper(ModelMapper.class);

    @Mapping(target = "brand", source = "modelId")
    Model toModel(ModelDTO dto);

    /*
    //java 8
   default Brand toBrand(Integer brId){
      Brand brand = new Brand();
      brand.setId(brId);
      return  brand;
    }

     */
}

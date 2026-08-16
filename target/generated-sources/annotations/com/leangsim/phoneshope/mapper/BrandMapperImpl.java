package com.leangsim.phoneshope.mapper;

import com.leangsim.phoneshope.dto.BrandDTO;
import com.leangsim.phoneshope.entity.Brand;
import javax.annotation.processing.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-16T12:10:18+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 26.0.1 (Oracle Corporation)"
)
public class BrandMapperImpl implements BrandMapper {

    @Override
    public Brand toBrand(BrandDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Brand brand = new Brand();

        if ( dto.getId() != null ) {
            brand.setId( dto.getId() );
        }
        brand.setName( dto.getName() );

        return brand;
    }

    @Override
    public BrandDTO toBrandDTO(Brand entity) {
        if ( entity == null ) {
            return null;
        }

        BrandDTO brandDTO = new BrandDTO();

        brandDTO.setId( (int) entity.getId() );
        brandDTO.setName( entity.getName() );

        return brandDTO;
    }
}

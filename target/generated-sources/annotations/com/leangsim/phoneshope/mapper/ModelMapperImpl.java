package com.leangsim.phoneshope.mapper;

import com.leangsim.phoneshope.dto.ModelDTO;
import com.leangsim.phoneshope.entity.Model;
import com.leangsim.phoneshope.service.BrandService;
import javax.annotation.processing.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-21T22:47:07+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 26.0.1 (Oracle Corporation)"
)
@Component
public class ModelMapperImpl implements ModelMapper {

    @Autowired
    private BrandService brandService;

    @Override
    public Model toModel(ModelDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Model model = new Model();

        model.setBrand( brandService.getById( dto.getBrandId() ) );
        if ( dto.getId() != null ) {
            model.setId( dto.getId() );
        }
        model.setName( dto.getName() );

        return model;
    }
}

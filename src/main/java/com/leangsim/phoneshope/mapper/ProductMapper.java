package com.leangsim.phoneshope.mapper;

import com.leangsim.phoneshope.dto.ProductDTO;
import com.leangsim.phoneshope.dto.ProductImportDTO;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.entity.ProductImportHistory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    // Product Entity ↔ ProductDTO
    @Mapping(target = "modelId", source = "model.id")
    @Mapping(target = "colorId", source = "color.id")
    ProductDTO toProductDTO(Product product);

    @Mapping(target = "model", ignore = true)
    @Mapping(target = "color", ignore = true)
    Product toProduct(ProductDTO productDTO);

    // ProductImportDTO + Product → ProductImportHistory
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "product", source = "product")
    @Mapping(target = "importUnit", source = "productImportDTO.importUnit")
    @Mapping(target = "pricePerUnit", source = "productImportDTO.importPrice")
    @Mapping(target = "dateImport", source = "productImportDTO.importDate")
    ProductImportHistory toProductImportHistory(ProductImportDTO productImportDTO, Product product);
}
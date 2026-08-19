package com.leangsim.phoneshope.mapper;

import com.leangsim.phoneshope.dto.ProductDTO;
import com.leangsim.phoneshope.dto.ProductImportDTO;
import com.leangsim.phoneshope.entity.Color;
import com.leangsim.phoneshope.entity.Model;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.entity.ProductImportHistory;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-19T22:58:31+0700",
    comments = "version: 1.6.3, compiler: javac, environment: Java 26.0.1 (Oracle Corporation)"
)
@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public ProductDTO toProductDTO(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductDTO productDTO = new ProductDTO();

        productDTO.setModelId( productModelId( product ) );
        productDTO.setColorId( productColorId( product ) );
        productDTO.setId( product.getId() );
        productDTO.setName( product.getName() );
        productDTO.setImagePath( product.getImagePath() );
        productDTO.setAvailableUnit( product.getAvailableUnit() );
        productDTO.setSalePrice( product.getSalePrice() );

        return productDTO;
    }

    @Override
    public Product toProduct(ProductDTO productDTO) {
        if ( productDTO == null ) {
            return null;
        }

        Product.ProductBuilder product = Product.builder();

        product.id( productDTO.getId() );
        product.name( productDTO.getName() );
        product.imagePath( productDTO.getImagePath() );
        product.availableUnit( productDTO.getAvailableUnit() );
        product.salePrice( productDTO.getSalePrice() );

        return product.build();
    }

    @Override
    public ProductImportHistory toProductImportHistory(ProductImportDTO productImportDTO, Product product) {
        if ( productImportDTO == null && product == null ) {
            return null;
        }

        ProductImportHistory.ProductImportHistoryBuilder productImportHistory = ProductImportHistory.builder();

        if ( productImportDTO != null ) {
            productImportHistory.importUnit( productImportDTO.getImportUnit() );
            productImportHistory.pricePerUnit( productImportDTO.getImportPrice() );
        }
        productImportHistory.product( product );

        return productImportHistory.build();
    }

    private Long productModelId(Product product) {
        Model model = product.getModel();
        if ( model == null ) {
            return null;
        }
        return model.getId();
    }

    private Long productColorId(Product product) {
        Color color = product.getColor();
        if ( color == null ) {
            return null;
        }
        return color.getId();
    }
}

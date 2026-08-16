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
    date = "2026-08-16T12:10:18+0700",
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

        Long id = productModelId( product );
        if ( id != null ) {
            productDTO.setModelId( id.intValue() );
        }
        Long id1 = productColorId( product );
        if ( id1 != null ) {
            productDTO.setColorId( id1.intValue() );
        }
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

        Product product = new Product();

        product.setId( productDTO.getId() );
        product.setName( productDTO.getName() );
        product.setImagePath( productDTO.getImagePath() );
        product.setAvailableUnit( productDTO.getAvailableUnit() );
        product.setSalePrice( productDTO.getSalePrice() );

        return product;
    }

    @Override
    public ProductImportHistory toProductImportHistory(ProductImportDTO productImportDTO, Product product) {
        if ( productImportDTO == null && product == null ) {
            return null;
        }

        ProductImportHistory productImportHistory = new ProductImportHistory();

        if ( productImportDTO != null ) {
            productImportHistory.setImportUnit( productImportDTO.getImportUnit() );
            productImportHistory.setPricePerUnit( productImportDTO.getImportPrice() );
            productImportHistory.setDateImport( productImportDTO.getImportDate() );
        }
        productImportHistory.setProduct( product );

        return productImportHistory;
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

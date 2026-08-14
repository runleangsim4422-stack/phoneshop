package com.leangsim.phoneshope.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductDTO {
    private Long id;
    private String name;
    private String imagePath;
    private Integer availableUnit;
    private BigDecimal salePrice;
    private Integer modelId;
    private Integer colorId;
}
package com.leangsim.phoneshope.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDTO {

    private Long id;

    @NotBlank(message = "Product name can't be blank")
    private String name;

    private String imagePath;

    @Min(value = 0, message = "Available unit must be >= 0")
    private Integer availableUnit;

    private BigDecimal salePrice;

    @NotNull(message = "Model id can't be null")
    private Long modelId;

    @NotNull(message = "Color id can't be null")
    private Long colorId;
}
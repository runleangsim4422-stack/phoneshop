package com.leangsim.phoneshope.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductSoldDTO {

    @NotNull(message = "Product id can't be null")
    private Long productId;

    @NotNull(message = "Number of unit can't be null")
    @Min(value = 1, message = "Number of unit must be greater than 0")
    private Integer numberOfUnit;
}
package com.leangsim.phoneshope.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PriceDTO {

    @NotNull(message = "Price can't be null")
    @DecimalMin(value = "0.000001", message = "Price must be greater than 0")
    private BigDecimal price;
}
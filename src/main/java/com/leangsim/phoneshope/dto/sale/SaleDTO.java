package com.leangsim.phoneshope.dto.sale;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.leangsim.phoneshope.dto.ProductSoldDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class SaleDTO {

    @NotEmpty(message = "Products can't be empty")
    @Valid
    private List<ProductSoldDTO> products;

    @NotNull(message = "Sale date can't be null")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate saleDate;
}
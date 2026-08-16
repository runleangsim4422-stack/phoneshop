package com.leangsim.phoneshope.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SaleDTO {
    private List<ProductSoldDTO> products;
    private LocalDateTime saleDate;

}

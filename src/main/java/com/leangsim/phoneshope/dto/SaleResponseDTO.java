package com.leangsim.phoneshope.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SaleResponseDTO {
    private Long id;
    private LocalDateTime soldDate;
    private List<SaleDetailDTO> saleDetails;
}
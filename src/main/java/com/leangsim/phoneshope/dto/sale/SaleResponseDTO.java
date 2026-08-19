package com.leangsim.phoneshope.dto.sale;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class SaleResponseDTO {

    private Long id;

    private LocalDate soldDate;

    private List<SaleDetailDTO> saleDetails;
}
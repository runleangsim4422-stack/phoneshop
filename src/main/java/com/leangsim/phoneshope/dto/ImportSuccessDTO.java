package com.leangsim.phoneshope.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImportSuccessDTO {

    private Integer row;
    private Long productId;
    private Long modelId;
    private Long colorId;
    private BigDecimal importPrice;
    private Integer importUnit;
    private LocalDate importDate;
}
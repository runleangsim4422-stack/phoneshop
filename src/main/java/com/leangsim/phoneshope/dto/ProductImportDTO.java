package com.leangsim.phoneshope.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductImportDTO {
    private Long productId;
    private Integer importUnit;
    private BigDecimal importPrice;
    private LocalDateTime importDate;
}
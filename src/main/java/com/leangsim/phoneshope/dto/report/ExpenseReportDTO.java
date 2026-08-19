package com.leangsim.phoneshope.dto.report;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class ExpenseReportDTO {
    private Long id;
    private String name;
    private LocalDate dateImport;   // ← LocalDate
    private Integer importUnit;
    private BigDecimal pricePerUnit;
    private BigDecimal totalExpense;
}

package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.dto.report.ExpenseReportDTO;
import com.leangsim.phoneshope.dto.report.ProductReportDTO;
import com.leangsim.phoneshope.projection.ProductSold;

import java.time.LocalDate;
import java.util.List;

public interface ReportService {

    List<ProductSold> getProductSold(LocalDate start, LocalDate end);

    List<ProductReportDTO> getProductReport(LocalDate startDate , LocalDate endDate);

    List<ExpenseReportDTO> getExpenseReport(LocalDate startDate , LocalDate endDate);

}
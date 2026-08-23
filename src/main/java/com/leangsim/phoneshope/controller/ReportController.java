package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.report.ExpenseReportDTO;
import com.leangsim.phoneshope.dto.report.ProductReportDTO;
import com.leangsim.phoneshope.projection.ProductSold;
import com.leangsim.phoneshope.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/product-sold")
    public ResponseEntity<List<ProductSold>> productSold(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end) {

        return ResponseEntity.ok(
                reportService.getProductSold(start, end)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/products")
    public ResponseEntity<List<ProductReportDTO>> getProductReport(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end) {

        return ResponseEntity.ok(
                reportService.getProductReport(start, end)
        );
    }

    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/expenses")
    public ResponseEntity<List<ExpenseReportDTO>> getExpenseReport(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate start,

            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate end) {

        return ResponseEntity.ok(
                reportService.getExpenseReport(start, end)
        );
    }
}
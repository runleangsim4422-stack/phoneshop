package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.ProductReportDTO;
import com.leangsim.phoneshope.projection.ProductSold;
import com.leangsim.phoneshope.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    //Query
    @GetMapping("/product-sold")
    public ResponseEntity<List<ProductSold>> productSold(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {

        return ResponseEntity.ok(reportService.getProductSold(start, end));
    }

    @GetMapping("/products")
    public ResponseEntity<List<ProductReportDTO>> getProductReport(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {

        return ResponseEntity.ok(reportService.getProductReport(start, end));
    }
}
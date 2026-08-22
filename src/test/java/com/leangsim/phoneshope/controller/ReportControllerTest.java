package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.report.ExpenseReportDTO;
import com.leangsim.phoneshope.dto.report.ProductReportDTO;
import com.leangsim.phoneshope.service.ReportService;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(ReportController.class)
class ReportControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReportService reportService;

    private final LocalDate start = LocalDate.of(2026, 1, 1);
    private final LocalDate end = LocalDate.of(2026, 12, 31);


    // =========================================================
    // GET /reports/product-sold
    // =========================================================

    @Test
    void testGetProductSold() throws Exception {

        when(reportService.getProductSold(
                any(LocalDate.class),
                any(LocalDate.class)
        )).thenReturn(List.of());

        mockMvc.perform(
                        get("/reports/product-sold")
                                .param("start", start.toString())
                                .param("end", end.toString())
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }


    // =========================================================
    // GET /reports/products
    // =========================================================

    @Test
    void testGetProductReport() throws Exception {

        ProductReportDTO dto = new ProductReportDTO();

        dto.setProductId(1L);
        dto.setProductName("iPhone 15 Pro");
        dto.setUnit(10);

        when(reportService.getProductReport(
                any(LocalDate.class),
                any(LocalDate.class)
        )).thenReturn(List.of(dto));

        mockMvc.perform(
                        get("/reports/products")
                                .param("start", start.toString())
                                .param("end", end.toString())
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].productId").value(1L))
                .andExpect(jsonPath("$[0].productName")
                        .value("iPhone 15 Pro"))
                .andExpect(jsonPath("$[0].unit").value(10));
    }


    // =========================================================
    // GET /reports/expenses
    // =========================================================

    @Test
    void testGetExpenseReport() throws Exception {

        ExpenseReportDTO dto = new ExpenseReportDTO();

        dto.setId(1L);
        dto.setName("iPhone 15 Pro");
        dto.setImportUnit(10);
        dto.setPricePerUnit(BigDecimal.valueOf(1300));
        dto.setDateImport(LocalDate.of(2026, 4, 12));
        dto.setTotalExpense(BigDecimal.valueOf(13000));

        when(reportService.getExpenseReport(
                any(LocalDate.class),
                any(LocalDate.class)
        )).thenReturn(List.of(dto));

        mockMvc.perform(
                        get("/reports/expenses")
                                .param("start", start.toString())
                                .param("end", end.toString())
                )
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].name")
                        .value("iPhone 15 Pro"))
                .andExpect(jsonPath("$[0].importUnit").value(10))
                .andExpect(jsonPath("$[0].totalExpense")
                        .value(13000));
    }


    // =========================================================
    // Missing parameters
    // GET /reports/expenses
    // =========================================================

    @Test
    void testGetExpenseReportMissingParamReturnsBadRequest()
            throws Exception {

        mockMvc.perform(
                        get("/reports/expenses")
                )
                .andExpect(status().isBadRequest());
    }
}
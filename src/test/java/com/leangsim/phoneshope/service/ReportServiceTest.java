package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.dto.report.ExpenseReportDTO;
import com.leangsim.phoneshope.entity.ProductImportHistory;
import com.leangsim.phoneshope.repository.ProductImportHistoryRepository;
import com.leangsim.phoneshope.repository.SaleDetailRepository;
import com.leangsim.phoneshope.service.impl.ReportServiceImpl;
import com.leangsim.phoneshope.spec.ProductImportHistorySpec;
import com.leangsim.phoneshope.util.ReportTestHelper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ReportServiceTest {

    @Mock
    private SaleDetailRepository saleDetailRepository;
    @Mock
    private ProductImportHistoryRepository productImportHistoryRepository;

    private ReportService reportService;

    @BeforeEach
    public void setup() {
        reportService = new ReportServiceImpl(saleDetailRepository, productImportHistoryRepository);
    }

    @Test
    public void testGetExpenseReport() {
        // given
        List<ProductImportHistory> historyList = ReportTestHelper.getProductImportHistory();
        LocalDate startDate = LocalDate.of(2026, 1, 1);
        LocalDate endDate = LocalDate.of(2026, 12, 31);

        when(productImportHistoryRepository.findAll(any(ProductImportHistorySpec.class)))
                .thenReturn(historyList);

        // when
        List<ExpenseReportDTO> result = reportService.getExpenseReport(startDate, endDate);

        // then
        assertNotNull(result);
        assertEquals(3, result.size());

        ExpenseReportDTO first = result.get(0);
        assertEquals(1L, first.getId());
        assertEquals("Iphone 15 pro", first.getName());
        assertEquals(10, first.getImportUnit());
        assertEquals(BigDecimal.valueOf(1300), first.getPricePerUnit());
        // 1300 * 10 = 13000
        assertEquals(0, BigDecimal.valueOf(13000).compareTo(first.getTotalExpense()));

        verify(productImportHistoryRepository).findAll(any(ProductImportHistorySpec.class));
    }

    @Test
    public void testGetExpenseReport_whenEmptyList_returnsEmptyList() {
        // given
        when(productImportHistoryRepository.findAll(any(ProductImportHistorySpec.class)))
                .thenReturn(List.of());

        // when
        List<ExpenseReportDTO> result = reportService.getExpenseReport(
                LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31));

        // then
        assertNotNull(result);
        assertEquals(0, result.size());
    }
}
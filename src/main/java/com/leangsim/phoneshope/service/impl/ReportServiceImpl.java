package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.dto.report.ExpenseReportDTO;
import com.leangsim.phoneshope.dto.report.ProductReportDTO;
import com.leangsim.phoneshope.entity.ProductImportHistory;
import com.leangsim.phoneshope.entity.SaleDetail;
import com.leangsim.phoneshope.projection.ProductSold;
import com.leangsim.phoneshope.repository.ProductImportHistoryRepository;
import com.leangsim.phoneshope.repository.SaleDetailRepository;
import com.leangsim.phoneshope.service.ReportService;
import com.leangsim.phoneshope.spec.ProductImportHistoryFilter;
import com.leangsim.phoneshope.spec.ProductImportHistorySpec;
import com.leangsim.phoneshope.spec.SaleDetailFilter;
import com.leangsim.phoneshope.spec.SaleDetailSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final SaleDetailRepository saleDetailRepository;
    private final ProductImportHistoryRepository productImportHistoryRepository;

    @Override
    public List<ProductSold> getProductSold(LocalDate start, LocalDate end) {
        return saleDetailRepository.findProductSold(start, end);
    }

    @Override
    public List<ProductReportDTO> getProductReport(LocalDate startDate, LocalDate endDate) {

        SaleDetailFilter filter = new SaleDetailFilter();
        filter.setStartDate(startDate);
        filter.setEndDate(endDate);

        List<SaleDetail> saleDetails = saleDetailRepository.findAll(new SaleDetailSpec(filter));

        return saleDetails.stream()
                .collect(Collectors.groupingBy(
                        SaleDetail::getProduct,
                        Collectors.summingInt(SaleDetail::getUnit)
                ))
                .entrySet().stream()
                .map(e -> {
                    ProductReportDTO dto = new ProductReportDTO();
                    dto.setProductId(e.getKey().getId());
                    dto.setProductName(e.getKey().getName());
                    dto.setUnit(e.getValue());
                    return dto;
                })
                .toList();
    }

    @Override
    public List<ExpenseReportDTO> getExpenseReport(LocalDate startDate, LocalDate endDate) {

        ProductImportHistoryFilter filter = new ProductImportHistoryFilter();
        filter.setStartDate(startDate);
        filter.setEndDate(endDate);

        List<ProductImportHistory> histories =
                productImportHistoryRepository.findAll(new ProductImportHistorySpec(filter));

        return histories.stream()
                .map(history -> {
                    ExpenseReportDTO dto = new ExpenseReportDTO();
                    dto.setId(history.getProduct().getId());
                    dto.setName(history.getProduct().getName());
                    dto.setImportUnit(history.getImportUnit());
                    dto.setPricePerUnit(history.getPricePerUnit());
                    dto.setDateImport(history.getDateImport());

                    BigDecimal price = history.getPricePerUnit() != null
                            ? history.getPricePerUnit()
                            : BigDecimal.ZERO;
                    int unit = history.getImportUnit() != null
                            ? history.getImportUnit()
                            : 0;

                    dto.setTotalExpense(price.multiply(BigDecimal.valueOf(unit)));
                    return dto;
                })
                .toList();
    }
}
package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.dto.ProductReportDTO;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.entity.SaleDetail;
import com.leangsim.phoneshope.projection.ProductSold;
import com.leangsim.phoneshope.repository.ProductRepository;
import com.leangsim.phoneshope.repository.SaleDetailRepository;
import com.leangsim.phoneshope.service.ReportService;
import com.leangsim.phoneshope.spec.SaleDetailFilter;
import com.leangsim.phoneshope.spec.SaleDetailSpec;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final SaleDetailRepository saleDetailRepository;
    private final ProductRepository productRepository;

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
}
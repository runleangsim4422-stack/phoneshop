package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.projection.ProductSold;
import com.leangsim.phoneshope.repository.SaleDetailRepository;
import com.leangsim.phoneshope.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final SaleDetailRepository saleDetailRepository;

    @Override
    public List<ProductSold> getProductSold(LocalDate start, LocalDate end) {
        return saleDetailRepository.findProductSold(start, end);
    }
}
package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.projection.ProductSold;

import java.time.LocalDate;
import java.util.List;

public interface ReportService {

    List<ProductSold> getProductSold(LocalDate start, LocalDate end);

}
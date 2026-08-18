package com.leangsim.phoneshope.repository;

import com.leangsim.phoneshope.entity.Sale;
import com.leangsim.phoneshope.projection.ProductSold;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {

    //List <ProductSold> findProductSold(LocalDate startDate, LocalDate endDate);
}
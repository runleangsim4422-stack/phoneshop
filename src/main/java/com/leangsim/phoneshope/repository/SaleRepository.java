package com.leangsim.phoneshope.repository;

import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.entity.Sale;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface SaleRepository extends JpaRepository<Sale, Long> {
}
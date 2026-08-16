package com.leangsim.phoneshope.repository;

import com.leangsim.phoneshope.entity.Sale;
import com.leangsim.phoneshope.entity.SaleDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface SaleDetailRepository extends JpaRepository<SaleDetail, Long> {
}
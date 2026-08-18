package com.leangsim.phoneshope.repository;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.leangsim.phoneshope.projection.ProductSold;
import com.leangsim.phoneshope.entity.SaleDetail;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;


public interface SaleDetailRepository extends JpaRepository<SaleDetail, Long>, JpaSpecificationExecutor<SaleDetail> {
   List<SaleDetail> findBySaleId(Long saleId);

   @Query("""
        SELECT sd.product.id AS productId,
               sd.product.name AS productName,
               SUM(sd.unit) AS unit,
               SUM(sd.amount) AS totalAmount
        FROM SaleDetail sd
        WHERE sd.sale.soldDate BETWEEN :start AND :end
        GROUP BY sd.product.id, sd.product.name
        ORDER BY SUM(sd.unit) DESC
        """)
   List<ProductSold> findProductSold(@Param("start") LocalDate start, @Param("end") LocalDate end);

}
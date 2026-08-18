package com.leangsim.phoneshope.spec;

import com.leangsim.phoneshope.entity.Sale;
import com.leangsim.phoneshope.entity.SaleDetail;
import jakarta.persistence.criteria.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@AllArgsConstructor
public class SaleDetailSpec implements Specification<SaleDetail> {

    private SaleDetailFilter detailFilter;

    @Override
    public @Nullable Predicate toPredicate(Root<SaleDetail> saleDetail, CriteriaQuery<?> query, CriteriaBuilder cb) {

        List<Predicate> predicates = new ArrayList<>();
        Join<SaleDetail, Sale> sale = saleDetail.join("sale");

        if (Objects.nonNull(detailFilter.getStartDate())){//detailFilter.getStartDate() != null

            //sale.get("soldDate");

            cb.greaterThanOrEqualTo(sale.get("soldDate"), detailFilter.getStartDate());
        }

        Predicate predicate = cb.and(predicates.toArray(Predicate[]::new));

        return predicate ;
    }
}

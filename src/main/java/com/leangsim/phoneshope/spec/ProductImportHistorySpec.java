package com.leangsim.phoneshope.spec;

import com.leangsim.phoneshope.entity.ProductImportHistory;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.jspecify.annotations.Nullable;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@AllArgsConstructor
public class ProductImportHistorySpec
        implements Specification<ProductImportHistory> {

    private final ProductImportHistoryFilter importHistoryFilter;

    @Override
    public @Nullable Predicate toPredicate(
            Root<ProductImportHistory> root,
            CriteriaQuery<?> query,
            CriteriaBuilder cb) {

        List<Predicate> predicates = new ArrayList<>();

        if (Objects.nonNull(importHistoryFilter.getStartDate())) {

            predicates.add(
                    cb.greaterThanOrEqualTo(
                            root.get("dateImport"),
                            importHistoryFilter.getStartDate()
                    )
            );
        }

        if (Objects.nonNull(importHistoryFilter.getEndDate())) {

            predicates.add(
                    cb.lessThanOrEqualTo(
                            root.get("dateImport"),
                            importHistoryFilter.getEndDate()
                    )
            );
        }

        return cb.and(
                predicates.toArray(Predicate[]::new)
        );
    }
}
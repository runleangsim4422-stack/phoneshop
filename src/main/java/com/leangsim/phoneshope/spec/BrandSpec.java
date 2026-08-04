package com.leangsim.phoneshope.spec;

import com.leangsim.phoneshope.entity.Brand;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

import java.util.ArrayList;
import java.util.List;

public class BrandSpec implements Specification<Brand> {

    private final BrandFilter brandFilter;

    public BrandSpec(BrandFilter brandFilter) {
        this.brandFilter = brandFilter;
    }

    @Override
    public Predicate toPredicate(Root<Brand> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        List<Predicate> predicates = new ArrayList<>();

        if (brandFilter.getId() != null) {
            predicates.add(cb.equal(root.get("id"), brandFilter.getId()));
        }

        if (brandFilter.getName() != null && !brandFilter.getName().isBlank()) {
            // case-insensitive "starts with"
            String pattern = brandFilter.getName().toLowerCase() + "%";
            predicates.add(cb.like(cb.lower(root.get("name")), pattern));
        }

        return cb.and(predicates.toArray(new Predicate[0]));
    }
}
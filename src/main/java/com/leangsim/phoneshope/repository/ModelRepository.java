package com.leangsim.phoneshope.repository;

import com.leangsim.phoneshope.entity.Model;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModelRepository extends JpaRepository<Model,Integer> {
    List<Model> findByBrandId(Integer brandId);
}

package com.leangsim.phoneshope.repository;

import com.leangsim.phoneshope.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BrandRepository extends JpaRepository<Brand,Integer>, JpaSpecificationExecutor<Brand> {

    //findByNameContainingIgnoreCase U can search name = one  charator or first mini charator
    List <Brand> findByNameContainingIgnoreCase(String name);
    List<Brand>findByNameLike(String name);

}

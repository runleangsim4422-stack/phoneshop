package com.leangsim.phoneshope.dto;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class BrandDTO {
    private Integer id;
    private String name;
    private Integer vs;

}

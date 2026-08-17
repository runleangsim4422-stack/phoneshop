package com.leangsim.phoneshope.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BrandDTO {

    private Long id;

    @NotBlank(message = "Brand name can't be blank")
    private String name;
}
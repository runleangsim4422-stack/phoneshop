package com.leangsim.phoneshope.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ModelDTO {

    private Long id;

    @NotBlank(message = "Model name can't be blank")
    private String name;

    @NotNull(message = "Brand id can't be null")
    private Long brandId;
}
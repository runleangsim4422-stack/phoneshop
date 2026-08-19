package com.leangsim.phoneshope.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImportErrorDTO {

    private Integer row;
    private String column;
    private String value;
    private String message;
}
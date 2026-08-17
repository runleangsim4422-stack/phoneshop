package com.leangsim.phoneshope.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ImportErrorDTO {
    private int row;
    private String column;
    private String value;
    private String message;
}
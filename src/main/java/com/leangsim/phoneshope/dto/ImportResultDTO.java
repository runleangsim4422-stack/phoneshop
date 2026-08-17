package com.leangsim.phoneshope.dto;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class ImportResultDTO {
    private int totalRows;
    private int successCount;
    private int failCount;
    private List<ImportErrorDTO> errors = new ArrayList<>();

    public void addError(int row, String column, String value, String message) {
        errors.add(new ImportErrorDTO(row, column, value, message));
        failCount++;
    }

    public void addSuccess() {
        successCount++;
    }
}
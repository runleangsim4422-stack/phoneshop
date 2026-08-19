package com.leangsim.phoneshope.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ImportResultDTO {

    private int totalRows;
    private int successCount;
    private int failCount;

    @Builder.Default
    private List<ImportSuccessDTO> successes = new ArrayList<>();

    @Builder.Default
    private List<ImportErrorDTO> errors = new ArrayList<>();

    public void addSuccess(ImportSuccessDTO success) {
        this.successes.add(success);
        this.successCount++;
    }

    public void addError(ImportErrorDTO error) {
        this.errors.add(error);
        this.failCount++;
    }

    public void addError(int row, String column, String value, String message) {
        this.addError(
                ImportErrorDTO.builder()
                        .row(row)
                        .column(column)
                        .value(value)
                        .message(message)
                        .build()
        );
    }
}
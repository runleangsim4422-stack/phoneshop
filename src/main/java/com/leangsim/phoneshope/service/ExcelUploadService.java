package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.dto.ImportResultDTO;
import com.leangsim.phoneshope.dto.ProductImportDTO;
import org.springframework.web.multipart.MultipartFile;

public interface ExcelUploadService {

    ImportResultDTO uploadExcel(MultipartFile file);

    void importProduct(ProductImportDTO importDTO);
}

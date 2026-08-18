package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.dto.SaleDTO;
import com.leangsim.phoneshope.dto.SaleResponseDTO;
import com.leangsim.phoneshope.entity.Sale;

import java.util.List;

public interface SaleService {
    void sell(SaleDTO saleDTO);
    SaleResponseDTO getById(Long id);
    List<SaleResponseDTO> getAll();
    void cancelSale(Long saleId);
}

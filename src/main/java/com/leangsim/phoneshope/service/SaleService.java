package com.leangsim.phoneshope.service;

import com.leangsim.phoneshope.dto.sale.SaleDTO;
import com.leangsim.phoneshope.dto.sale.SaleResponseDTO;

import java.util.List;

public interface SaleService {
    void sell(SaleDTO saleDTO);
    SaleResponseDTO getById(Long id);
    List<SaleResponseDTO> getAll();
    void cancelSale(Long saleId);
}

package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.sale.SaleDTO;
import com.leangsim.phoneshope.service.SaleService;
import jakarta.validation.Valid;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;

@WebMvcTest(SaleController.class)
public class SaleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SaleService saleService;

    @PostMapping
    public ResponseEntity<?> sell(@Valid@RequestBody SaleDTO saleDTO){
        saleService.sell(saleDTO);

        return ResponseEntity.ok().build();
    }

    @Test
    void testSell() throws Exception{

        SaleDTO saleDTO = new SaleDTO();

        saleDTO.setSaleDate(LocalDate.of(2026,8,20));
    }

}

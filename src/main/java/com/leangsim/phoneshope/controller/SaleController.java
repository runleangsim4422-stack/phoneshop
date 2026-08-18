package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.SaleDTO;
import com.leangsim.phoneshope.service.SaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/sales")
@RequiredArgsConstructor
public class SaleController {

    private final SaleService saleService;

    @PostMapping
    public ResponseEntity<?> sell(@Valid @RequestBody SaleDTO saleDTO) {
        saleService.sell(saleDTO);
        return ResponseEntity.ok().build();
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(saleService.getById(id));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(saleService.getAll());
    }

    @PostMapping("{id}/cancel")
    public ResponseEntity<?> cancelSale(@PathVariable Long id) {
        saleService.cancelSale(id);
        return ResponseEntity.ok().build();
    }

    /*
    @DeleteMapping("{id}")
    public ResponseEntity<?> cancelSale(@PathVariable Long id) {
        saleService.cancelSale(id);
        return ResponseEntity.ok().build();
    }

     */
}
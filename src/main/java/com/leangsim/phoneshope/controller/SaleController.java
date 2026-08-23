package com.leangsim.phoneshope.controller;

import com.leangsim.phoneshope.dto.sale.SaleDTO;
import com.leangsim.phoneshope.service.SaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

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

    @PreAuthorize("hasAnyRole('ADMIN', 'SALE', 'USER')")
    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        return ResponseEntity.ok(saleService.getById(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SALE', 'USER')")
    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(saleService.getAll());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'SALE', 'USER')")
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
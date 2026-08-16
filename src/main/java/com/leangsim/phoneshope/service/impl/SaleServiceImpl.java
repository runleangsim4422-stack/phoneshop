package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.dto.ProductSoldDTO;
import com.leangsim.phoneshope.dto.SaleDTO;
import com.leangsim.phoneshope.dto.SaleDetailDTO;
import com.leangsim.phoneshope.dto.SaleResponseDTO;
import com.leangsim.phoneshope.entity.Product;
import com.leangsim.phoneshope.entity.Sale;
import com.leangsim.phoneshope.entity.SaleDetail;
import com.leangsim.phoneshope.exception.APIException;
import com.leangsim.phoneshope.repository.ProductRepository;
import com.leangsim.phoneshope.repository.SaleDetailRepository;
import com.leangsim.phoneshope.repository.SaleRepository;
import com.leangsim.phoneshope.service.ProductService;
import com.leangsim.phoneshope.service.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SaleServiceImpl implements SaleService {

    private final ProductService productService;
    private final ProductRepository productRepository;
    private final SaleRepository saleRepository;
    private final SaleDetailRepository saleDetailRepository;

    @Override
    @Transactional
    public void sell(SaleDTO saleDTO) {
        validate(saleDTO);
        saveSale(saleDTO);
        updateStock(saleDTO);
    }

    @Override
    public SaleResponseDTO getById(Long id) {
        Sale sale = saleRepository.findById(id)
                .orElseThrow(() -> new APIException(HttpStatus.NOT_FOUND, "Sale not found with id: " + id));
        return toResponseDTO(sale);
    }

    @Override
    public List<SaleResponseDTO> getAll() {
        return saleRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    private void saveSale(SaleDTO saleDTO) {
        Sale sale = new Sale();
        sale.setSoldDate(saleDTO.getSaleDate());
        Sale savedSale = saleRepository.save(sale);

        List<SaleDetail> saleDetails = saleDTO.getProducts().stream()
                .map(ps -> {
                    SaleDetail detail = new SaleDetail();
                    detail.setSale(savedSale);
                    detail.setProduct(productRepository.getReferenceById(ps.getProductId()));
                    detail.setUnit(ps.getNumberOfUnit());
                    return detail;
                })
                .toList();

        saleDetailRepository.saveAll(saleDetails);
    }

    private void updateStock(SaleDTO saleDTO) {
        saleDTO.getProducts().forEach(ps -> {
            Product product = productRepository.findById(ps.getProductId())
                    .orElseThrow(() -> new APIException(HttpStatus.NOT_FOUND, "Product not found"));
            product.setAvailableUnit(product.getAvailableUnit() - ps.getNumberOfUnit());
            productRepository.save(product);
        });
    }

    private void validate(SaleDTO saleDTO) {
        List<Long> productIds = saleDTO.getProducts().stream()
                .map(ProductSoldDTO::getProductId)
                .toList();

        productIds.forEach(productService::getById);

        Map<Long, Product> productMap = productRepository.findAllById(productIds).stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));

        saleDTO.getProducts().forEach(ps -> {
            Product product = productMap.get(ps.getProductId());
            if (product.getAvailableUnit() < ps.getNumberOfUnit()) {
                throw new APIException(HttpStatus.BAD_REQUEST,
                        "Product [%s] is not enough in stock!".formatted(product.getName()));
            }
        });
    }

    // ========== បំលែង Sale → SaleResponseDTO ==========
    private SaleResponseDTO toResponseDTO(Sale sale) {
        SaleResponseDTO dto = new SaleResponseDTO();
        dto.setId(sale.getId());
        dto.setSoldDate(sale.getSoldDate());

        List<SaleDetailDTO> details = sale.getSaleDetails().stream()
                .map(sd -> {
                    SaleDetailDTO d = new SaleDetailDTO();
                    d.setProductId(sd.getProduct().getId());
                    d.setProductName(sd.getProduct().getName());
                    d.setUnit(sd.getUnit());
                    return d;
                })
                .toList();

        dto.setSaleDetails(details);
        return dto;
    }
}
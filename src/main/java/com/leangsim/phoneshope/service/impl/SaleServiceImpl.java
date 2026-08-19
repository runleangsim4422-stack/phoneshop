package com.leangsim.phoneshope.service.impl;

import com.leangsim.phoneshope.dto.ProductSoldDTO;
import com.leangsim.phoneshope.dto.sale.SaleDTO;
import com.leangsim.phoneshope.dto.sale.SaleDetailDTO;
import com.leangsim.phoneshope.dto.sale.SaleResponseDTO;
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

    @Override
    @Transactional
    public void cancelSale(Long saleId) {
        // 1. Check Sale
        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new APIException(HttpStatus.NOT_FOUND, "Sale not found with id: " + saleId));

        // 2. Found SaleDetails by saleId
        List<SaleDetail> saleDetails = saleDetailRepository.findBySaleId(saleId);

        // 3. Return stock
        saleDetails.forEach(detail -> {
            Product product = detail.getProduct();
            product.setAvailableUnit(product.getAvailableUnit() + detail.getUnit());
            productRepository.save(product);
        });

        // 4. Delete SaleDetails
        saleDetailRepository.deleteAll(saleDetails);

        // 5. Delete Sale
        saleRepository.delete(sale);
    }


    private void saveSale(SaleDTO saleDTO) {
        Sale sale = new Sale();

        // Handles type compatibility depending on whether Sale entity or SaleDTO uses LocalDate/LocalDateTime
        if (saleDTO.getSaleDate() != null) {
            // If sale.setSoldDate accepts LocalDate and saleDTO.getSaleDate() returns LocalDate:
            // sale.setSoldDate(saleDTO.getSaleDate());

            // If one is LocalDate and the other is LocalDateTime, use one of these conversions:
            // sale.setSoldDate(saleDTO.getSaleDate().atStartOfDay()); // LocalDate -> LocalDateTime
            // sale.setSoldDate(saleDTO.getSaleDate().toLocalDate());  // LocalDateTime -> LocalDate

            sale.setSoldDate(saleDTO.getSaleDate());
        }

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

        // Converts to LocalDate or sets directly based on your entity/dto configuration
        if (sale.getSoldDate() != null) {
            // If sale.getSoldDate() returns LocalDateTime and dto.setSoldDate accepts LocalDate:
            // dto.setSoldDate(sale.getSoldDate().toLocalDate());

            dto.setSoldDate(sale.getSoldDate());
        }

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
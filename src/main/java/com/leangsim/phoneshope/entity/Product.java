package com.leangsim.phoneshope.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "products", uniqueConstraints = {@UniqueConstraint(columnNames = {"model_id","color_i"})})
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;                    // ប្រើ Long ជំនួស long (អាច null)

    @Column(name = "product_name", unique = true, nullable = false)
    private String name;

    @Column(name = "image_path")
    private String imagePath;

    @Column(name = "available_unit")
    private Integer availableUnit;

    @ManyToOne
    @JoinColumn(name = "model_id")
    private Model model;

    @ManyToOne
    @JoinColumn(name = "color_id")
    private Color color;

    // Prevents negative prices (0.00 is allowed)
    @DecimalMin(value = "0.00", message = "Sale price cannot be negative")
    @Column(name = "sale_price", precision = 10, scale = 2)
    private BigDecimal salePrice;;
}
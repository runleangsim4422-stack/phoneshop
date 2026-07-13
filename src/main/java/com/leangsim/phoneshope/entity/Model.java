package com.leangsim.phoneshope.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Generated;
import org.springframework.aot.generate.GeneratedTypeReference;

@Data
@Entity
@Table(name = "model")
public class Model {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @ManyToOne
    @JoinColumn(name = "brandId")
    private Brand brand;

}

package com.leangsim.phoneshope.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;


@Data
@Entity

@Table(name ="sale")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "sale_id")
    private long id;

    @Column(name = "sold_date")
    private LocalDateTime soldDate;

}

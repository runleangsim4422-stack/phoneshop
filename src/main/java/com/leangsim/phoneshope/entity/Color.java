package com.leangsim.phoneshope.entity;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity

@Table(name ="colors")
public class Color {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "color_id")
    private long id;

    @Column(name = "color_name")
    private String name;

    //private int version;
}

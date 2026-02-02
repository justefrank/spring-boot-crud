package com.isi.crud_springboot.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.Year;

@Entity
@Table(name = "products")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "le type de produit ne peut pas être null")
    private ProductType productType;

    @NotBlank(message = "la marque ne peut pas être null")
    private String brand;


    @NotBlank( message = "le modèle ne peut pas être null")
    private String model;

    @jakarta.validation.constraints.NotNull(message = "le prix ne peut pas être null")
    @Positive
    private Double price;

    @jakarta.validation.constraints.NotNull(message = "l'année ne peut pas être null")
    private Year year;
}

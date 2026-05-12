package com.exam.avis.dto;

import lombok.Data;

@Data
public class ProduitDTO {
    private Long id;
    private String nom;
    private Double prix;
    private Integer stock;
}
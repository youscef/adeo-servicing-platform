package com.adeo.productservice.dto;

import lombok.Data;

// ─────────────────────────────────────────────────
// Ce qu'on expose vers l'extérieur (BFF, frontend)
// On choisit exactement quels champs montrer
// ─────────────────────────────────────────────────
@Data
public class ProductResponseDTO {

    private Long id;
    private String name;
    private String category;
    private Double price;
    private String unit;
    private String reference;
    private String description;
}
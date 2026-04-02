package com.adeo.productservice.dto;

import lombok.Data;

// ─────────────────────────────────────────────────
// DTO = Data Transfer Object
// Ce que le client HTTP envoie pour créer un produit
// Pas d'id → c'est la base de données qui le génère
// ─────────────────────────────────────────────────
@Data
public class ProductRequestDTO {

    private String name;
    private String category;
    private Double price;
    private String description;
    private String unit;
    private String reference;
}
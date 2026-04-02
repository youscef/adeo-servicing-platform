package com.adeo.productservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// ─────────────────────────────────────────────────
// Cet objet représente l'événement publié dans Kafka
// quand un client achète un produit.
//
// Il sera sérialisé en JSON (texte) avant d'être
// envoyé dans Kafka, puis désérialisé par les
// autres microservices qui l'écoutent.
//
// @Builder : permet d'écrire :
// ProductPurchasedEventDTO.builder()
//     .productId(1L)
//     .category("CARRELAGE")
//     .build()
// ─────────────────────────────────────────────────
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductPurchasedEventDTO {

    // Identifiant unique de la commande
    // ex : "CMD-20240401-001"
    private String orderId;

    // Informations du produit acheté
    private Long productId;
    private String productName;
    private String category;    // ex : "CARRELAGE"
    private String unit;        // ex : "m²"

    // Informations pour le calcul de prix
    private Double quantity;    // ex : 25.5 m²
    private String location;    // ex : "PARIS"
}
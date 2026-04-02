package com.adeo.servicingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Copie exacte de l'événement publié par product-service
// Les champs doivent être identiques pour que Jackson
// puisse désérialiser correctement le JSON reçu
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductPurchasedEventDTO {

    private String orderId;
    private Long productId;
    private String productName;
    private String category;
    private String unit;
    private Double quantity;
    private String location;
}
package com.adeo.servicingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Événement publié quand les services sont trouvés
// pricing-service va recevoir cet événement
// pour calculer le prix final
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceSelectedEventDTO {

    private String orderId;
    private Long serviceId;
    private String serviceName;
    private String category;
    private Double quantity;
    private String location;
    private Double basePrice;
}
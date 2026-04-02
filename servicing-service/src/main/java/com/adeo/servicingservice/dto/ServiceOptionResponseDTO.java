package com.adeo.servicingservice.dto;

import lombok.Data;

// Ce qu'on expose vers le BFF et le frontend
@Data
public class ServiceOptionResponseDTO {

    private Long id;
    private String name;
    private String category;
    private String description;
    private String unit;
    private Double basePrice;
}
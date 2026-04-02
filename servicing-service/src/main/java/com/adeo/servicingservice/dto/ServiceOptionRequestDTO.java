package com.adeo.servicingservice.dto;

import lombok.Data;

// Ce qu'on reçoit pour créer un service
@Data
public class ServiceOptionRequestDTO {

    private String name;
    private String category;
    private String description;
    private String unit;
    private Double basePrice;
    private Boolean active;
}
package com.adeo.servicingservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Cette entité représente un service proposé
// ex : "Pose carrelage", "Livraison spécialisée", "Découpe carrelage"
@Entity
@Table(name = "service_option")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ServiceOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;           // ex : "Pose carrelage"

    @Column(nullable = false, length = 50)
    private String category;       // ex : "CARRELAGE"
    // doit correspondre à la catégorie produit

    @Column(length = 500)
    private String description;    // ex : "Pose par artisan certifié"

    // Unité de facturation du service
    // ex : "m²", "forfait", "heure"
    @Column(nullable = false, length = 20)
    private String unit;

    // Tarif de base avant calcul final
    // Le pricing-service appliquera ensuite
    // ses règles pour le prix définitif
    @Column(nullable = false)
    private Double basePrice;

    // true  = service actif et proposable
    // false = service désactivé temporairement
    @Column(nullable = false)
    private Boolean active;
}
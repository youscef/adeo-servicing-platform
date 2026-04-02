package com.adeo.productservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "product")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    // @Id : cette colonne est la clé primaire de la table
    // @GeneratedValue : la valeur est générée automatiquement (1, 2, 3...)
    // IDENTITY = délègue la génération à PostgreSQL (SERIAL)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Column : définit les contraintes de la colonne
    // nullable = false → NOT NULL en SQL
    // length = 100    → VARCHAR(100)
    @Column(nullable = false, length = 100)
    private String name;           // ex : "Carrelage grès cérame mat"

    // La catégorie détermine quels services seront proposés
    // ex : "CARRELAGE", "CUISINE", "SALLE_DE_BAIN", "PEINTURE"
    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false)
    private Double price;          // prix unitaire du produit

    @Column(length = 500)
    private String description;    // description optionnelle

    // Unité de mesure : "m²", "pièce", "ml", "kg"
    // Utilisée pour le calcul de prix du service
    @Column(nullable = false, length = 20)
    private String unit;

    // Référence interne du produit (ex : "CAR-001")
    @Column(unique = true, length = 50)
    private String reference;
}
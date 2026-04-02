package com.adeo.productservice.mapper;

import com.adeo.productservice.dto.ProductRequestDTO;
import com.adeo.productservice.dto.ProductResponseDTO;
import com.adeo.productservice.model.Product;
import org.mapstruct.Mapper;

// ─────────────────────────────────────────────────
// @Mapper : dit à MapStruct de générer automatiquement
// le code de conversion entre les objets
//
// componentModel = "spring" : le mapper devient un @Bean
// Spring → on peut l'injecter avec @Autowired partout
// ─────────────────────────────────────────────────
@Mapper(componentModel = "spring")
public interface ProductMapper {

    // MapStruct compare les noms de champs automatiquement
    // name → name, category → category, etc.
    // Si les noms sont identiques → copie automatique
    Product toEntity(ProductRequestDTO dto);

    ProductResponseDTO toResponseDTO(Product product);
}
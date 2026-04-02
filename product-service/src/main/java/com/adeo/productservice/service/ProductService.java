package com.adeo.productservice.service;

import com.adeo.productservice.dto.ProductPurchasedEventDTO;
import com.adeo.productservice.dto.ProductRequestDTO;
import com.adeo.productservice.dto.ProductResponseDTO;
import com.adeo.productservice.mapper.ProductMapper;
import com.adeo.productservice.model.Product;
import com.adeo.productservice.repository.ProductRepository;
import com.adeo.productservice.repository.kafka.ProductKafkaProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    private final ProductKafkaProducer productKafkaProducer;

    // ── Tous les produits — paginés ──────────────────────────
    // Page<T> contient :
    //   - le contenu (liste des produits)
    //   - numéro de page actuelle
    //   - nombre total de pages
    //   - nombre total d'éléments
    public Page<ProductResponseDTO> getAllProducts(Pageable pageable) {
        log.info("Récupération produits — page={} size={}",
                pageable.getPageNumber(), pageable.getPageSize());

        // .map() sur une Page transforme chaque élément
        // sans perdre les infos de pagination
        return productRepository.findAll(pageable)
                .map(productMapper::toResponseDTO);
    }

    // ── Par catégorie — paginés ──────────────────────────────
    public Page<ProductResponseDTO> getProductsByCategory(
            String category, Pageable pageable) {

        log.info("Récupération produits catégorie={} — page={} size={}",
                category, pageable.getPageNumber(), pageable.getPageSize());

        return productRepository.findByCategory(category, pageable)
                .map(productMapper::toResponseDTO);
    }

    // ── Par id — pas de pagination (on cherche un seul élément) ──
    public ProductResponseDTO getProductById(Long id) {
        log.info("Récupération produit id={}", id);
        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Produit introuvable : id=" + id));
        return productMapper.toResponseDTO(product);
    }

    // ── Création ─────────────────────────────────────────────
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {
        log.info("Création produit : {}", requestDTO.getName());
        Product product = productMapper.toEntity(requestDTO);
        Product saved = productRepository.save(product);
        log.info("Produit créé id={}", saved.getId());
        return productMapper.toResponseDTO(saved);
    }

    public ProductResponseDTO purchaseProduct(
            Long productId, Double quantity, String location) {

        log.info("Achat produit id={} quantity={} location={}",
                productId, quantity, location);

        // 1. Récupère le produit
        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Produit introuvable : id=" + productId));

        // 2. Génère un identifiant unique de commande
        // UUID.randomUUID() génère un identifiant unique garanti
        // ex : "CMD-550e8400-e29b-41d4-a716-446655440000"
        String orderId = "CMD-" + UUID.randomUUID().toString();

        // 3. Construit l'événement Kafka
        ProductPurchasedEventDTO event = ProductPurchasedEventDTO.builder()
                .orderId(orderId)
                .productId(product.getId())
                .productName(product.getName())
                .category(product.getCategory())
                .unit(product.getUnit())
                .quantity(quantity)
                .location(location)
                .build();

        // 4. Publie dans Kafka
        // servicing-service va recevoir cet événement
        // et proposer les services disponibles
        productKafkaProducer.publishProductPurchased(event);

        log.info("Commande créée orderId={}", orderId);

        return productMapper.toResponseDTO(product);
    }
}
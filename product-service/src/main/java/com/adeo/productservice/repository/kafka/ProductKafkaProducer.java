package com.adeo.productservice.repository.kafka;

import com.adeo.productservice.dto.ProductPurchasedEventDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Repository;

// ─────────────────────────────────────────────────
// @Repository : on marque cette classe comme couche
// d'accès à une source de données — ici Kafka.
// Même principe que ProductRepository pour PostgreSQL.
//
// KafkaTemplate<String, String> :
//   - String = type de la clé du message
//   - String = type de la valeur (on envoie du JSON en texte)
//
// ObjectMapper : composant Jackson qui convertit
// un objet Java en chaîne JSON et vice-versa.
// Spring le crée automatiquement, on l'injecte.
// ─────────────────────────────────────────────────
@Repository
@RequiredArgsConstructor
@Slf4j
public class ProductKafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    // Nom du topic en constante
    // Évite les fautes de frappe dans le code
    private static final String TOPIC_PRODUCT_PURCHASED = "product-purchased";

    // ── Publie un événement "produit acheté" ─────────────────
    public void publishProductPurchased(ProductPurchasedEventDTO event) {
        try {
            // 1. Convertit l'objet Java en JSON
            // ex : {"orderId":"CMD-001","productId":1,"category":"CARRELAGE"...}
            String message = objectMapper.writeValueAsString(event);

            // 2. Envoie dans Kafka
            // send(topic, clé, valeur)
            // La clé = orderId pour que les messages
            // d'une même commande aillent dans la même partition
            kafkaTemplate.send(
                    TOPIC_PRODUCT_PURCHASED,
                    event.getOrderId(),
                    message
            );

            log.info("Événement publié sur [{}] — orderId={} productId={}",
                    TOPIC_PRODUCT_PURCHASED,
                    event.getOrderId(),
                    event.getProductId());

        } catch (Exception e) {
            log.error("Erreur publication Kafka [{}] : {}",
                    TOPIC_PRODUCT_PURCHASED, e.getMessage());
            throw new RuntimeException(
                    "Impossible de publier l'événement Kafka", e);
        }
    }
}
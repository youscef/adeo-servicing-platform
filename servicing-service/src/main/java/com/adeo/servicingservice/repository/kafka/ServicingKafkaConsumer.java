package com.adeo.servicingservice.repository.kafka;

import com.adeo.servicingservice.dto.ProductPurchasedEventDTO;
import com.adeo.servicingservice.service.ServicingService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@Slf4j
public class ServicingKafkaConsumer {

    private final ObjectMapper objectMapper;
    private final ServicingService servicingService;

    // Écoute le topic "product-purchased"
    // Dès qu'un produit est acheté dans product-service
    // cette méthode est appelée automatiquement
    @KafkaListener(
            topics = "product-purchased",
            groupId = "servicing-service-group"
    )
    public void onProductPurchased(String message) {
        try {
            log.info("Message reçu de [product-purchased] : {}", message);

            // 1. Désérialise le JSON en objet Java
            ProductPurchasedEventDTO event = objectMapper.readValue(
                    message,
                    ProductPurchasedEventDTO.class
            );

            // 2. Délègue au service métier
            // Le service va chercher les options disponibles
            // et publier dans Kafka
            servicingService.proposeServicesForProduct(event);

        } catch (Exception e) {
            log.error("Erreur traitement [product-purchased] : {}",
                    e.getMessage());
        }
    }
}
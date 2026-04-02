package com.adeo.servicingservice.repository.kafka;

import com.adeo.servicingservice.dto.ServiceSelectedEventDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
@Slf4j
public class ServicingKafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    private static final String TOPIC_SERVICE_SELECTED = "service-selected";

    public void publishServiceSelected(ServiceSelectedEventDTO event) {
        try {
            // 1. Convertit l'objet en JSON
            String message = objectMapper.writeValueAsString(event);

            // 2. Envoie dans Kafka
            // clé = orderId pour garder l'ordre des messages
            kafkaTemplate.send(
                    TOPIC_SERVICE_SELECTED,
                    event.getOrderId(),
                    message
            );

            log.info("Événement publié sur [{}] — orderId={} serviceId={}",
                    TOPIC_SERVICE_SELECTED,
                    event.getOrderId(),
                    event.getServiceId());

        } catch (Exception e) {
            log.error("Erreur publication Kafka [{}] : {}",
                    TOPIC_SERVICE_SELECTED, e.getMessage());
            throw new RuntimeException(
                    "Impossible de publier l'événement Kafka", e);
        }
    }
}
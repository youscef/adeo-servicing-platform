package com.adeo.productservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

// ─────────────────────────────────────────────────
// @Configuration : Spring lit cette classe au démarrage
// et enregistre tous les @Bean qu'elle contient.
//
// Chaque @Bean NewTopic crée le topic dans Kafka
// s'il n'existe pas déjà.
// ─────────────────────────────────────────────────
@Configuration
public class KafkaTopicConfig {

    // Topic publié par product-service
    // Écouté par : servicing-service
    @Bean
    public NewTopic productPurchasedTopic() {
        return TopicBuilder
                .name("product-purchased")
                // 1 partition suffit pour commencer
                // En production on mettrait plus
                .partitions(1)
                // 1 réplica car on a 1 seul broker Kafka
                .replicas(1)
                .build();
    }

    // Topic écouté par product-service
    // Publié par : pricing-service
    // Permet de mettre à jour la commande avec le prix calculé
    @Bean
    public NewTopic priceCalculatedTopic() {
        return TopicBuilder
                .name("price-calculated")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
package com.adeo.servicingservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    // Topic écouté par servicing-service
    // Publié par product-service
    @Bean
    public NewTopic productPurchasedTopic() {
        return TopicBuilder
                .name("product-purchased")
                .partitions(1)
                .replicas(1)
                .build();
    }

    // Topic publié par servicing-service
    // Écouté par pricing-service
    @Bean
    public NewTopic serviceSelectedTopic() {
        return TopicBuilder
                .name("service-selected")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
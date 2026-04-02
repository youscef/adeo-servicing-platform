package com.adeo.productservice.repository.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Repository;

// ─────────────────────────────────────────────────
// Ce consumer écoute le topic "price-calculated"
// publié par pricing-service.
//
// Quand le prix est calculé, on reçoit l'événement
// ici pour mettre à jour la commande.
// ─────────────────────────────────────────────────
@Repository
@RequiredArgsConstructor
@Slf4j
public class ProductKafkaConsumer {

    private final ObjectMapper objectMapper;

    // ─────────────────────────────────────────────────
    // @KafkaListener : Spring écoute ce topic en permanence.
    // Dès qu'un message arrive, cette méthode est appelée.
    //
    // topics   = le topic à écouter
    // groupId  = identifiant du groupe de consommateurs.
    //            Si deux instances du même service tournent,
    //            elles se partagent les messages.
    // ─────────────────────────────────────────────────
    @KafkaListener(
            topics = "price-calculated",
            groupId = "product-service-group"
    )
    public void onPriceCalculated(String message) {
        try {
            log.info("Prix reçu de [price-calculated] : {}", message);

            // Ici on traitera le message dans une prochaine étape
            // quand on aura créé l'entité Order (commande)

        } catch (Exception e) {
            log.error("Erreur traitement [price-calculated] : {}",
                    e.getMessage());
        }
    }
}
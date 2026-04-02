package com.adeo.servicingservice.service;

import com.adeo.servicingservice.dto.ProductPurchasedEventDTO;
import com.adeo.servicingservice.dto.ServiceOptionRequestDTO;
import com.adeo.servicingservice.dto.ServiceOptionResponseDTO;
import com.adeo.servicingservice.dto.ServiceSelectedEventDTO;
import com.adeo.servicingservice.mapper.ServiceOptionMapper;
import com.adeo.servicingservice.model.ServiceOption;
import com.adeo.servicingservice.repository.ServiceOptionRepository;
import com.adeo.servicingservice.repository.kafka.ServicingKafkaProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ServicingService {

    private final ServiceOptionRepository serviceOptionRepository;
    private final ServiceOptionMapper serviceOptionMapper;
    private final ServicingKafkaProducer servicingKafkaProducer;

    // ── Récupère les services par catégorie — paginés ────────
    public Page<ServiceOptionResponseDTO> getServicesByCategory(
            String category, Pageable pageable) {

        log.info("Récupération services catégorie={}", category);

        Page<ServiceOption> servicePage =
                serviceOptionRepository.findByCategoryAndActiveTrue(
                        category, pageable);

        Page<ServiceOptionResponseDTO> responseDTO = servicePage.map(
                serviceOption -> serviceOptionMapper.toResponseDTO(serviceOption)
        );

        return responseDTO;
    }

    // ── Crée un service ──────────────────────────────────────
    public ServiceOptionResponseDTO createServiceOption(
            ServiceOptionRequestDTO requestDTO) {

        log.info("Création service : {}", requestDTO.getName());

        ServiceOption serviceOption = serviceOptionMapper.toEntity(requestDTO);
        ServiceOption saved = serviceOptionRepository.save(serviceOption);

        log.info("Service créé id={}", saved.getId());

        return serviceOptionMapper.toResponseDTO(saved);
    }

    // ── Appelé par le consumer Kafka ─────────────────────────
    // Reçoit l'événement "produit acheté"
    // Cherche les services disponibles pour cette catégorie
    // Publie chaque service dans Kafka pour que
    // pricing-service calcule le prix
    public void proposeServicesForProduct(ProductPurchasedEventDTO event) {

        log.info("Proposition services pour orderId={} catégorie={}",
                event.getOrderId(), event.getCategory());

        // 1. Cherche tous les services actifs pour cette catégorie
        List<ServiceOption> services =
                serviceOptionRepository.findByCategoryAndActiveTrue(
                        event.getCategory());

        if (services.isEmpty()) {
            log.warn("Aucun service trouvé pour catégorie={}",
                    event.getCategory());
            return;
        }

        // 2. Pour chaque service trouvé, publie un événement Kafka
        // pricing-service va calculer le prix de chaque service
        services.forEach(service -> {

            ServiceSelectedEventDTO selectedEvent =
                    ServiceSelectedEventDTO.builder()
                            .orderId(event.getOrderId())
                            .serviceId(service.getId())
                            .serviceName(service.getName())
                            .category(service.getCategory())
                            .quantity(event.getQuantity())
                            .location(event.getLocation())
                            .basePrice(service.getBasePrice())
                            .build();

            servicingKafkaProducer.publishServiceSelected(selectedEvent);

            log.info("Service proposé : {} pour orderId={}",
                    service.getName(), event.getOrderId());
        });
    }
}
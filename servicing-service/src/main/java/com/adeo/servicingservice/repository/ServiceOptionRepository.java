package com.adeo.servicingservice.repository;

import com.adeo.servicingservice.model.ServiceOption;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceOptionRepository
        extends JpaRepository<ServiceOption, Long> {

    // Récupère les services d'une catégorie — paginés
    // SELECT * FROM service_option
    // WHERE category = ? AND active = true
    // LIMIT ? OFFSET ?
    Page<ServiceOption> findByCategoryAndActiveTrue(
            String category, Pageable pageable);

    // Sans pagination — utilisé par le consumer Kafka
    // pour récupérer tous les services d'une catégorie
    List<ServiceOption> findByCategoryAndActiveTrue(String category);
}
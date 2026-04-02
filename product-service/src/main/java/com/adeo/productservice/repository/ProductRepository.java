package com.adeo.productservice.repository;

import com.adeo.productservice.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // ✅ Page<Product> + Pageable = pagination automatique
    // Spring génère : SELECT * FROM product WHERE category = ?
    //                 LIMIT ? OFFSET ?
    Page<Product> findByCategory(String category, Pageable pageable);

    Optional<Product> findByReference(String reference);
}
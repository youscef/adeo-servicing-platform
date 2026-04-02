package com.adeo.productservice.controller;

import com.adeo.productservice.dto.ProductRequestDTO;
import com.adeo.productservice.dto.ProductResponseDTO;
import com.adeo.productservice.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // GET /api/v1/products?page=0&size=10&sort=name,asc
    //
    // @RequestParam : lit les paramètres dans l'URL (?page=0&size=10)
    // defaultValue  : valeur utilisée si le paramètre est absent
    //
    // La réponse Page<T> contient automatiquement :
    // {
    //   "content": [...],        ← la liste des produits
    //   "totalElements": 150,    ← total en base
    //   "totalPages": 15,        ← nombre de pages
    //   "number": 0,             ← page actuelle
    //   "size": 10               ← taille demandée
    // }
    @GetMapping
    public ResponseEntity<Page<ProductResponseDTO>> getAllProducts(
            @RequestParam(defaultValue = "0")   int page,
            @RequestParam(defaultValue = "10")  int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc")  String sortDir) {

        // Sort.Direction.fromString : convertit "asc"/"desc" en objet Sort
        Sort.Direction direction = Sort.Direction.fromString(sortDir);

        // PageRequest.of : construit l'objet Pageable
        // page=0, size=10, trié par "name" ASC
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(direction, sortBy));

        return ResponseEntity.ok(productService.getAllProducts(pageable));
    }

    // GET /api/v1/products/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(
            @PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // GET /api/v1/products/category/{category}?page=0&size=10
    @GetMapping("/category/{category}")
    public ResponseEntity<Page<ProductResponseDTO>> getByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0")    int page,
            @RequestParam(defaultValue = "10")   int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc")  String sortDir) {

        Sort.Direction direction = Sort.Direction.fromString(sortDir);
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(direction, sortBy));

        return ResponseEntity.ok(
                productService.getProductsByCategory(category, pageable));
    }

    @PostMapping("/{id}/purchase")
    public ResponseEntity<ProductResponseDTO> purchaseProduct(
            @PathVariable Long id,
            // @RequestParam : lit les paramètres dans l'URL
            // ?quantity=25.5&location=PARIS
            @RequestParam Double quantity,
            @RequestParam String location) {

        return ResponseEntity.ok(
                productService.purchaseProduct(id, quantity, location));
    }

    // POST /api/v1/products
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(
            @RequestBody ProductRequestDTO requestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.createProduct(requestDTO));
    }
}

package com.adeo.servicingservice.controller;

import com.adeo.servicingservice.dto.ServiceOptionRequestDTO;
import com.adeo.servicingservice.dto.ServiceOptionResponseDTO;
import com.adeo.servicingservice.service.ServicingService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/services")
@RequiredArgsConstructor
public class ServicingController {

    private final ServicingService servicingService;

    // GET /api/v1/services/category/CARRELAGE?page=0&size=10
    @GetMapping("/category/{category}")
    public ResponseEntity<Page<ServiceOptionResponseDTO>> getByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0")    int page,
            @RequestParam(defaultValue = "10")   int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc")  String sortDir) {

        Sort.Direction direction = Sort.Direction.fromString(sortDir);
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(direction, sortBy));

        return ResponseEntity.ok(
                servicingService.getServicesByCategory(category, pageable));
    }

    // POST /api/v1/services
    @PostMapping
    public ResponseEntity<ServiceOptionResponseDTO> createServiceOption(
            @RequestBody ServiceOptionRequestDTO requestDTO) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(servicingService.createServiceOption(requestDTO));
    }
}
package com.adeo.servicingservice.mapper;

import com.adeo.servicingservice.dto.ServiceOptionRequestDTO;
import com.adeo.servicingservice.dto.ServiceOptionResponseDTO;
import com.adeo.servicingservice.model.ServiceOption;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServiceOptionMapper {

    // @Mapping : quand un champ source et destination
    // ont des noms différents, on le précise ici
    // Ici tous les noms sont identiques → pas besoin
    ServiceOption toEntity(ServiceOptionRequestDTO dto);

    ServiceOptionResponseDTO toResponseDTO(ServiceOption serviceOption);
}
package com.example.perfumeriaapi.mapper;

import com.example.perfumeriaapi.dto.PresentationDTO;
import com.example.perfumeriaapi.model.Presentation;
import org.springframework.stereotype.Component;

@Component
public class PresentationMapper {

    public PresentationDTO toDTO(Presentation entity) {
        return PresentationDTO.builder()
                .id(entity.getId())
                .type(entity.getType())
                .capacityMl(entity.getCapacityMl())
                .price(entity.getPrice())
                .stock(entity.getStock())
                .build();
    }

    public Presentation toEntity(PresentationDTO dto) {
        Presentation entity = new Presentation();
        entity.setId(dto.getId());
        entity.setType(dto.getType());
        entity.setCapacityMl(dto.getCapacityMl());
        entity.setPrice(dto.getPrice());
        entity.setStock(dto.getStock());
        return entity;
    }
}
package com.example.perfumeriaapi.mapper;

import com.example.perfumeriaapi.dto.PerfumeDTO;
import com.example.perfumeriaapi.model.Perfume;
import org.springframework.stereotype.Component;

@Component
public class PerfumeMapper {

    public PerfumeDTO toDTO(Perfume perfume) {
        return PerfumeDTO.builder()
                .id(perfume.getId())
                .name(perfume.getName())
                .brand(perfume.getBrand())
                .description(perfume.getDescription())
                .imageUrl(perfume.getImageUrl())
                .build();
    }

    public Perfume toEntity(PerfumeDTO dto) {
        Perfume perfume = new Perfume();
        perfume.setId(dto.getId());
        perfume.setName(dto.getName());
        perfume.setBrand(dto.getBrand());
        perfume.setDescription(dto.getDescription());
        perfume.setImageUrl(dto.getImageUrl());
        return perfume;
    }
}
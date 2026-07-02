package com.example.perfumeriaapi.mapper;

import com.example.perfumeriaapi.dto.RecommendedUseDTO;
import com.example.perfumeriaapi.model.RecommendedUse;
import org.springframework.stereotype.Component;

@Component
public class RecommendedUseMapper {

    public RecommendedUseDTO toDTO(RecommendedUse entity) {
        return RecommendedUseDTO.builder()
                .id(entity.getId())
                .timeOfDay(entity.getTimeOfDay())
                .weather(entity.getWeather())
                .build();
    }

    public RecommendedUse toEntity(RecommendedUseDTO dto) {
        RecommendedUse entity = new RecommendedUse();
        entity.setId(dto.getId());
        entity.setTimeOfDay(dto.getTimeOfDay());
        entity.setWeather(dto.getWeather());
        return entity;
    }
}
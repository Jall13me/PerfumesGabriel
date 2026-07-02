package com.example.perfumeriaapi.mapper;

import com.example.perfumeriaapi.dto.OlfactoryFamilyDTO;
import com.example.perfumeriaapi.model.OlfactoryFamily;
import org.springframework.stereotype.Component;

@Component
public class OlfactoryFamilyMapper {

    public OlfactoryFamilyDTO toDTO(OlfactoryFamily entity) {
        return OlfactoryFamilyDTO.builder()
                .id(entity.getId())
                .primaryCategory(entity.getPrimaryCategory())
                .topNotes(entity.getTopNotes())
                .heartNotes(entity.getHeartNotes())
                .baseNotes(entity.getBaseNotes())
                .build();
    }

    public OlfactoryFamily toEntity(OlfactoryFamilyDTO dto) {
        OlfactoryFamily entity = new OlfactoryFamily();
        entity.setId(dto.getId());
        entity.setPrimaryCategory(dto.getPrimaryCategory());
        entity.setTopNotes(dto.getTopNotes());
        entity.setHeartNotes(dto.getHeartNotes());
        entity.setBaseNotes(dto.getBaseNotes());
        return entity;
    }
}
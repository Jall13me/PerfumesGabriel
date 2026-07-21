package com.example.perfumeriaapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PerfumeDetailDTO {
    private Integer id;
    private String name;
    private String brand;
    private String description;
    private String imageUrl;

    private OlfactoryFamilyDTO olfactoryFamily;
    private List<PresentationDTO> presentations;
    private RecommendedUseDTO recommendedUse;
}
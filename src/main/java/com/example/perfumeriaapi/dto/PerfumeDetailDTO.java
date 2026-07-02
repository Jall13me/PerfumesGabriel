package com.example.perfumeriaapi.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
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
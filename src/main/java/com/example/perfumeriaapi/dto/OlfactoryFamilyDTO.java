package com.example.perfumeriaapi.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OlfactoryFamilyDTO {
    private Integer id;
    private String primaryCategory;
    private String topNotes;
    private String heartNotes;
    private String baseNotes;
}
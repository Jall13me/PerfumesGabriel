package com.example.perfumeriaapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OlfactoryFamilyDTO {
    private Integer id;
    private String primaryCategory;
    private String topNotes;
    private String heartNotes;
    private String baseNotes;
}
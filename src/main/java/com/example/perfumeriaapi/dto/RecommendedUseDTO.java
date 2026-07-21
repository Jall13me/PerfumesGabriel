package com.example.perfumeriaapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RecommendedUseDTO {
    private Integer id;
    private String timeOfDay;
    private String weather;
}
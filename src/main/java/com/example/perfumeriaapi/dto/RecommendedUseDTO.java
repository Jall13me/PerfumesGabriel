package com.example.perfumeriaapi.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RecommendedUseDTO {
    private Integer id;
    private String timeOfDay;
    private String weather;
}
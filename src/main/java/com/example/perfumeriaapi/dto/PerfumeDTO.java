package com.example.perfumeriaapi.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PerfumeDTO {
    private Integer id;
    private String name;
    private String brand;
    private String description;
    private String imageUrl;
}
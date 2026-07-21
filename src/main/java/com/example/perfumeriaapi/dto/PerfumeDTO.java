package com.example.perfumeriaapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PerfumeDTO {
    private Integer id;
    private String name;
    private String brand;
    private String description;
    private String imageUrl;
}
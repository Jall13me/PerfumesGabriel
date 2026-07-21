package com.example.perfumeriaapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PresentationDTO {
    private Integer id;
    private String type;
    private Integer capacityMl;
    private BigDecimal price;
    private Integer stock;
}
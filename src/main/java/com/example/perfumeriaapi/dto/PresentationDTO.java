package com.example.perfumeriaapi.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Builder
public class PresentationDTO {
    private Integer id;
    private String type;
    private Integer capacityMl;
    private BigDecimal price;
    private Integer stock;
}
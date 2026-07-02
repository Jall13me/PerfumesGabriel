package com.example.perfumeriaapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "usos_recomendados")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendedUse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "perfume_id", nullable = false)
    private Perfume perfume;

    @Column(name = "momento_dia", nullable = false, length = 50)
    private String timeOfDay;

    @Column(name = "clima", nullable = false, length = 50)
    private String weather;
}
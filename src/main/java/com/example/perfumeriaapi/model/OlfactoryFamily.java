package com.example.perfumeriaapi.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "familias_olfativas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OlfactoryFamily {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @OneToOne
    @JoinColumn(name = "perfume_id", nullable = false)
    private Perfume perfume;

    @Column(name = "categoria_principal", nullable = false, length = 50)
    private String primaryCategory;

    @Column(name = "notas_salida", length = 255)
    private String topNotes;

    @Column(name = "notas_corazon", length = 255)
    private String heartNotes;

    @Column(name = "notas_fondo", length = 255)
    private String baseNotes;
}
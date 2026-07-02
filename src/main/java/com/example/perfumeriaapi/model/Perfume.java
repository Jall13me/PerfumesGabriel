package com.example.perfumeriaapi.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "perfumes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Perfume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 150)
    private String name;

    @Column(name = "marca", nullable = false, length = 100)
    private String brand;

    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String description;

    @Column(name = "imagen_url")
    private String imageUrl;

    @Column(name = "estado", length = 20)
    private String status = "ACTIVE";

    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
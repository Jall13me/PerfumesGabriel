package com.example.perfumeriaapi.service;

import com.example.perfumeriaapi.model.Perfume;
import java.util.List;

public interface PerfumeService {
    List<Perfume> findAllPerfumes();
    Perfume findById(Integer id);
    Perfume savePerfume(Perfume perfume); // Unificado
    Perfume update(Integer id, Perfume perfume);
    void delete(Integer id);
}
package com.example.perfumeriaapi.service;

import com.example.perfumeriaapi.model.Perfume;
import com.example.perfumeriaapi.dto.PerfumeDetailDTO;
import java.util.List;

public interface PerfumeService {
    List<Perfume> findAllPerfumes();
    Perfume findById(Integer id);
    Perfume savePerfume(Perfume perfume); // Unificado
    Perfume update(Integer id, Perfume perfume);
    void delete(Integer id);

    PerfumeDetailDTO savePerfumeWithDetails(PerfumeDetailDTO dto);
    PerfumeDetailDTO getPerfumeDetail(Integer id);
}
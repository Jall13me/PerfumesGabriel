package com.example.perfumeriaapi.controller;

import com.example.perfumeriaapi.dto.PerfumeDTO;
import com.example.perfumeriaapi.dto.PerfumeDetailDTO;
import com.example.perfumeriaapi.mapper.PerfumeMapper;
import com.example.perfumeriaapi.service.PerfumeService; // <--- CAMBIO: Importamos la Interfaz
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/perfumes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PerfumeController {

    private final PerfumeService perfumeService; // <--- CAMBIO: Usamos la Interfaz en lugar del Impl
    private final PerfumeMapper perfumeMapper;

    @GetMapping
    public ResponseEntity<List<PerfumeDTO>> getAllPerfumes() {
        List<PerfumeDTO> perfumeDTOs = perfumeService.findAllPerfumes().stream()
                .map(perfumeMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(perfumeDTOs);
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<PerfumeDetailDTO> getPerfumeDetail(@PathVariable Integer id) {
        return ResponseEntity.ok(perfumeService.getPerfumeDetail(id));
    }

    @PostMapping("/detail")
    public ResponseEntity<PerfumeDetailDTO> createPerfumeComplete(@RequestBody PerfumeDetailDTO detailDTO) {
        var savedDetail = perfumeService.savePerfumeWithDetails(detailDTO);
        return ResponseEntity.ok(savedDetail);
    }

    @PostMapping
    public ResponseEntity<PerfumeDTO> createPerfume(@RequestBody PerfumeDTO perfumeDTO) {
        var entity = perfumeMapper.toEntity(perfumeDTO);
        var saved = perfumeService.savePerfume(entity);
        return ResponseEntity.ok(perfumeMapper.toDTO(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerfume(@PathVariable Integer id) {
        perfumeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
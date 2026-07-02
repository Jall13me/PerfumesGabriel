package com.example.perfumeriaapi.controller;

import com.example.perfumeriaapi.dto.PerfumeDTO;
import com.example.perfumeriaapi.dto.PerfumeDetailDTO;
import com.example.perfumeriaapi.mapper.PerfumeMapper;
import com.example.perfumeriaapi.service.impl.PerfumeServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/perfumes")
@RequiredArgsConstructor
public class PerfumeController {

    private final PerfumeServiceImpl perfumeService;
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
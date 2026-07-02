package com.example.perfumeriaapi.service.impl;

import com.example.perfumeriaapi.dto.*;
import com.example.perfumeriaapi.mapper.*;
import com.example.perfumeriaapi.model.Perfume;
import com.example.perfumeriaapi.repository.*;
import com.example.perfumeriaapi.service.PerfumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerfumeServiceImpl implements PerfumeService {

    private final PerfumeRepository repository;
    private final OlfactoryFamilyRepository olfactoryFamilyRepository;
    private final PresentationRepository presentationRepository;
    private final RecommendedUseRepository recommendedUseRepository;
    private final OlfactoryFamilyMapper olfactoryFamilyMapper;
    private final PresentationMapper presentationMapper;
    private final RecommendedUseMapper recommendedUseMapper;

    @Override
    public List<Perfume> findAllPerfumes() {
        return repository.findAll();
    }

    @Override
    public Perfume findById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Perfume no encontrado con ID: " + id));
    }

    @Override
    public Perfume savePerfume(Perfume perfume) {
        return repository.save(perfume);
    }

    @Override
    public Perfume update(Integer id, Perfume perfume) {
        return repository.findById(id).map(existingPerfume -> {
            perfume.setId(id);
            return repository.save(perfume);
        }).orElseThrow(() -> new RuntimeException("No se puede actualizar, el perfume no existe"));
    }

    @Override
    public void delete(Integer id) {
        if (!repository.existsById(id))
            throw new RuntimeException("No se puede eliminar, ID no encontrado: " + id);
        repository.deleteById(id);
    }

    public PerfumeDetailDTO getPerfumeDetail(Integer id) {
        Perfume perfume = findById(id);

        var family = olfactoryFamilyRepository.findByPerfumeId(id);
        var presentations = presentationRepository.findAllByPerfumeId(id);
        var use = recommendedUseRepository.findByPerfumeId(id);

        return PerfumeDetailDTO.builder()
                .id(perfume.getId())
                .name(perfume.getName())
                .brand(perfume.getBrand())
                .description(perfume.getDescription())
                .imageUrl(perfume.getImageUrl())
                .olfactoryFamily(family != null ? olfactoryFamilyMapper.toDTO(family) : null)
                .presentations(presentations != null ? presentations.stream().map(presentationMapper::toDTO).collect(Collectors.toList()) : List.of())
                .recommendedUse(use != null ? recommendedUseMapper.toDTO(use) : null)
                .build();
    }
}
package com.example.perfumeriaapi.repository;

import com.example.perfumeriaapi.model.RecommendedUse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecommendedUseRepository extends JpaRepository<RecommendedUse, Integer> {
    RecommendedUse findByPerfumeId(Integer perfumeId);
}
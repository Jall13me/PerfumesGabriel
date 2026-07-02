package com.example.perfumeriaapi.repository;

import com.example.perfumeriaapi.model.OlfactoryFamily;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OlfactoryFamilyRepository extends JpaRepository<OlfactoryFamily, Integer> {
    OlfactoryFamily findByPerfumeId(Integer perfumeId);
}
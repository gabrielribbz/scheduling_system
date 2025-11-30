package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.AvailabilityEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AvailabilityRepository extends JpaRepository<AvailabilityEntity, Integer> {
}
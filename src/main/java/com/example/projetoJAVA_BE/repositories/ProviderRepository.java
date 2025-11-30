package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.ProviderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProviderRepository extends JpaRepository<ProviderEntity, Integer> {

    Optional<ProviderEntity> findByCpf(String cpf);
    Optional<ProviderEntity> findByEmail(String email);
}
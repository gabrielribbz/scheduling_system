package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<ClientEntity, Integer> {

    Optional<ClientEntity> findByCpf(String cpf);
    Optional<ClientEntity> findByEmail(String email);
}
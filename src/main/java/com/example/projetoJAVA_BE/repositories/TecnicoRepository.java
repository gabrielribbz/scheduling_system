package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.TecnicoEntity; // <-- CORRIGIDO
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
// NOME DA INTERFACE CORRIGIDO para bater com o nome do arquivo
public interface TecnicoRepository extends JpaRepository<TecnicoEntity, Integer> { // <-- CORRIGIDO

    // Métodos de validação para Tecnico
    Optional<TecnicoEntity> findByCpf(String cpf); // <-- CORRIGIDO
    Optional<TecnicoEntity> findByEmail(String email); // <-- CORRIGIDO
}
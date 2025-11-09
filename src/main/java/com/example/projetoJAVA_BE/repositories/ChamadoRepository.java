package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.ChamadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChamadoRepository extends JpaRepository<ChamadoEntity, Integer> {
    // Nenhum método customizado é necessário por enquanto
}
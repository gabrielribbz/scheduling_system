// path: .../repositories/ChamadoRepository.java
package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.ChamadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChamadoRepository extends JpaRepository<ChamadoEntity, Integer> {
}
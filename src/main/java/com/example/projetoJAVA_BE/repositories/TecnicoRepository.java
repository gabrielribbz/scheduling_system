// path: .../repositories/TecnicoRepository.java
package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.TecnicoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TecnicoRepository extends JpaRepository<TecnicoEntity, Integer> {
}
// path: .../repositories/ClienteRepository.java
package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {
}
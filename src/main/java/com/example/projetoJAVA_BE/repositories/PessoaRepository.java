// path: .../repositories/PessoaRepository.java
package com.example.projetoJAVA_BE.repositories;

import com.example.projetoJAVA_BE.domain.PessoaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PessoaRepository extends JpaRepository<PessoaEntity, Integer> {
    Optional<PessoaEntity> findByCpf(String cpf);
    Optional<PessoaEntity> findByEmail(String email);
}
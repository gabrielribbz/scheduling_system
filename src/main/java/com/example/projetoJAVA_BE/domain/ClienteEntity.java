// path: src/main/java/com/example/projetoJAVA_BE/domain/Cliente.java
package com.example.projetoJAVA_BE.domain;

import com.example.projetoJAVA_BE.domain.enums.Perfil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class ClienteEntity extends PessoaEntity {
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    @OneToMany(mappedBy = "cliente")
    private List<ChamadoEntity> chamadoEntities = new ArrayList<>();

    public ClienteEntity() {
        super();
        addPerfil(Perfil.CLIENTE);
    }

    public ClienteEntity(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.CLIENTE);
    }

    public List<ChamadoEntity> getChamados() {
        return chamadoEntities;
    }

    public void setChamados(List<ChamadoEntity> chamadoEntities) {
        this.chamadoEntities = chamadoEntities;
    }
}
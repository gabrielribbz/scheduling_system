// path: src/main/java/com/example/projetoJAVA_BE/domain/Tecnico.java
package com.example.projetoJAVA_BE.domain;

import com.example.projetoJAVA_BE.domain.enums.Perfil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
public class TecnicoEntity extends PessoaEntity {
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    @OneToMany(mappedBy = "tecnico")
    private List<ChamadoEntity> chamadoEntities = new ArrayList<>();

    public TecnicoEntity() {
        super();
        addPerfil(Perfil.TECNICO);
    }



    public TecnicoEntity(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.TECNICO);
    }

    public List<ChamadoEntity> getChamados() {
        return chamadoEntities;
    }

    public void setChamados(List<ChamadoEntity> chamadoEntities) {
        this.chamadoEntities = chamadoEntities;
    }
}
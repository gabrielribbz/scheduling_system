package com.example.projetoJAVA_BE.domain;

import com.example.projetoJAVA_BE.domain.enums.Perfil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serial;
import java.util.ArrayList;
import java.util.HashSet; // Importado
import java.util.List;
import java.util.Set; // Importado
import java.util.stream.Collectors; // Importado

@Entity
@Table(name = "tecnicos")
public class TecnicoEntity extends PessoaEntity {
    @Serial
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    @OneToMany(mappedBy = "tecnico")
    private List<ChamadoEntity> chamadoEntities = new ArrayList<>();

    // --- LÓGICA DE PERFIS ADICIONADA AQUI ---
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "PERFIS_TECNICO") // Tabela separada
    protected Set<Integer> perfis = new HashSet<>();
    // --- FIM DA ADIÇÃO ---

    public TecnicoEntity() {
        super();
        // A superclasse não adiciona mais o Perfil.CLIENTE
        addPerfil(Perfil.CLIENTE); // Todo técnico também é cliente
        addPerfil(Perfil.TECNICO);
    }

    public TecnicoEntity(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.CLIENTE);
        addPerfil(Perfil.TECNICO);
    }

    public List<ChamadoEntity> getChamados() {
        return chamadoEntities;
    }

    public void setChamados(List<ChamadoEntity> chamadoEntities) {
        this.chamadoEntities = chamadoEntities;
    }

    // --- MÉTODOS DE PERFIS ADICIONADOS AQUI ---
    public Set<Perfil> getPerfis() {
        return perfis.stream().map(Perfil::toEnum).collect(Collectors.toSet());
    }

    public void addPerfil(Perfil perfil) {
        this.perfis.add(perfil.getCodigo());
    }
    // --- FIM DA ADIÇÃO ---
}
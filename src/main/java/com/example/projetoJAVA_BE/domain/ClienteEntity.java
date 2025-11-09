package com.example.projetoJAVA_BE.domain;

import com.example.projetoJAVA_BE.domain.enums.Perfil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.HashSet; // Importado
import java.util.List;
import java.util.Set; // Importado
import java.util.stream.Collectors; // Importado

@Entity
@Table(name = "clientes")
public class ClienteEntity extends PessoaEntity {
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    @OneToMany(mappedBy = "cliente")
    private List<ChamadoEntity> chamadoEntities = new ArrayList<>();

    // --- LÓGICA DE PERFIS ADICIONADA AQUI ---
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "PERFIS_CLIENTE") // Tabela separada
    protected Set<Integer> perfis = new HashSet<>();
    // --- FIM DA ADIÇÃO ---


    public ClienteEntity() {
        super();
        addPerfil(Perfil.CLIENTE); // Adiciona o perfil no construtor
    }

    public ClienteEntity(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.CLIENTE); // Adiciona o perfil no construtor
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
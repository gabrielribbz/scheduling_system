package com.example.projetoJAVA_BE.domain;

import com.example.projetoJAVA_BE.domain.enums.Prioridade;
import com.example.projetoJAVA_BE.domain.enums.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "chamados")
public class ChamadoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataAbertura = LocalDate.now();

    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataFechamento;

    @Enumerated(EnumType.ORDINAL) // Salva o Enum como 0, 1, 2
    private Prioridade prioridade;

    @Enumerated(EnumType.ORDINAL) // Salva o Enum como 0, 1, 2
    private Status status;

    private String titulo;
    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "tecnico_id") // Coluna no BD
    private TecnicoEntity tecnico; // Variável Java

    @ManyToOne
    @JoinColumn(name = "cliente_id") // Coluna no BD
    private ClienteEntity cliente; // Variável Java

    public ChamadoEntity() {
        super();
    }

    public ChamadoEntity(Integer id, Prioridade prioridade, Status status, String titulo, String observacoes, TecnicoEntity tecnico, ClienteEntity cliente) {
        super();
        this.id = id;
        this.prioridade = prioridade;
        this.status = status;
        this.titulo = titulo;
        this.observacoes = observacoes;
        this.tecnico = tecnico;
        this.cliente = cliente;
    }

    // Getters e Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getDataAbertura() {
        return dataAbertura;
    }

    public void setDataAbertura(LocalDate dataAbertura) {
        this.dataAbertura = dataAbertura;
    }

    public LocalDate getDataFechamento() {
        return dataFechamento;
    }

    public void setDataFechamento(LocalDate dataFechamento) {
        this.dataFechamento = dataFechamento;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public TecnicoEntity getTecnico() {
        return tecnico;
    }

    public void setTecnico(TecnicoEntity tecnicoEntity) {
        this.tecnico = tecnicoEntity;
    }

    public ClienteEntity getCliente() {
        return cliente;
    }

    public void setCliente(ClienteEntity clienteEntity) {
        this.cliente = clienteEntity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChamadoEntity that = (ChamadoEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
package com.example.projetoJAVA_BE.domain;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore; // Importante para evitar erro de serialização

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

@Entity
@Table(name = "services")
public class ServiceEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private Integer duration;

    private BigDecimal price;

    // --- CORREÇÃO: Relacionamento adicionado ---
    @ManyToOne
    @JoinColumn(name = "provider_id") // Define a chave estrangeira no banco
    @JsonIgnore // Evita loop infinito ao buscar o JSON (Serviço -> Prestador -> Serviços...)
    private ProviderEntity provider;
    // -------------------------------------------

    public ServiceEntity() {
    }

    // Construtor completo (atualizado com o provider)
    public ServiceEntity(Integer id, String name, Integer duration, BigDecimal price, ProviderEntity provider) {
        this.id = id;
        this.name = name;
        this.duration = duration;
        this.price = price;
        this.provider = provider;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    // --- NOVOS GETTERS E SETTERS ---
    public ProviderEntity getProvider() {
        return provider;
    }

    public void setProvider(ProviderEntity provider) {
        this.provider = provider;
    }
    // -------------------------------

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ServiceEntity that = (ServiceEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
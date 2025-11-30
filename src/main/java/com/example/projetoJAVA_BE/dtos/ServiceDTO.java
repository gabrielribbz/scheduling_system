package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.ServiceEntity;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.math.BigDecimal;

public class ServiceDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;

    @NotNull(message = "O campo NOME é obrigatório")
    private String name;

    @NotNull(message = "O campo DURAÇÃO é obrigatório")
    private Integer duration;

    @NotNull(message = "O campo PREÇO é obrigatório")
    private BigDecimal price;

    public ServiceDTO() {
    }

    public ServiceDTO(ServiceEntity obj) {
        this.id = obj.getId();
        this.name = obj.getName();
        this.duration = obj.getDuration();
        this.price = obj.getPrice();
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
}
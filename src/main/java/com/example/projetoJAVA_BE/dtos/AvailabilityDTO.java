package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.AvailabilityEntity;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalTime;

public class AvailabilityDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;

    @NotNull(message = "O campo PROVEDOR é obrigatório")
    private Integer provider;

    @NotNull(message = "O campo DIA DA SEMANA é obrigatório")
    private DayOfWeek dayOfWeek;

    @NotNull(message = "O campo HORA DE INÍCIO é obrigatório")
    private LocalTime startTime;

    @NotNull(message = "O campo HORA DE TÉRMINO é obrigatório")
    private LocalTime endTime;

    private String providerName;

    public AvailabilityDTO() {
    }

    public AvailabilityDTO(AvailabilityEntity obj) {
        this.id = obj.getId();
        this.provider = obj.getProvider().getId();
        this.dayOfWeek = obj.getDayOfWeek();
        this.startTime = obj.getStartTime();
        this.endTime = obj.getEndTime();
        this.providerName = obj.getProvider().getNome();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getProvider() {
        return provider;
    }

    public void setProvider(Integer provider) {
        this.provider = provider;
    }

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }
}
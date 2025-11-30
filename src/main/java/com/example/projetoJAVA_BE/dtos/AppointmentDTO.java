package com.example.projetoJAVA_BE.dtos;

import com.example.projetoJAVA_BE.domain.AppointmentEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;

public class AppointmentDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;

    @NotNull(message = "O campo CLIENTE é obrigatório")
    private Integer client;

    @NotNull(message = "O campo PROVEDOR é obrigatório")
    private Integer provider;

    @NotNull(message = "O campo SERVIÇO é obrigatório")
    private Integer service;

    @JsonFormat(pattern = "dd/MM/yyyy HH:mm")
    @NotNull(message = "O campo DATA/HORA é obrigatório")
    private LocalDateTime appointmentDateTime;

    private String clientName;
    private String providerName;
    private String serviceName;

    public AppointmentDTO() {
        super();
    }

    public AppointmentDTO(AppointmentEntity obj) {
        this.id = obj.getId();
        this.client = obj.getClient().getId();
        this.provider = obj.getProvider().getId();
        this.service = obj.getService().getId();
        this.appointmentDateTime = obj.getAppointmentDateTime();
        this.clientName = obj.getClient().getNome();
        this.providerName = obj.getProvider().getNome();
        this.serviceName = obj.getService().getName();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getClient() {
        return client;
    }

    public void setClient(Integer client) {
        this.client = client;
    }

    public Integer getProvider() {
        return provider;
    }

    public void setProvider(Integer provider) {
        this.provider = provider;
    }

    public Integer getService() {
        return service;
    }

    public void setService(Integer service) {
        this.service = service;
    }

    public LocalDateTime getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getProviderName() {
        return providerName;
    }

    public void setProviderName(String providerName) {
        this.providerName = providerName;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }
}
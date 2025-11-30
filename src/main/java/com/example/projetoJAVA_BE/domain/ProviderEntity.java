package com.example.projetoJAVA_BE.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "providers")
public class ProviderEntity extends UserEntity {
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    @OneToMany(mappedBy = "provider")
    private List<ServiceEntity> services = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "provider")
    private List<AvailabilityEntity> availabilities = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "provider")
    private List<AppointmentEntity> appointments = new ArrayList<>();

    public ProviderEntity() {
        super();
    }

    public ProviderEntity(Integer id, String nome, String cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
    }

    public List<ServiceEntity> getServices() {
        return services;
    }

    public void setServices(List<ServiceEntity> services) {
        this.services = services;
    }

    public List<AvailabilityEntity> getAvailabilities() {
        return availabilities;
    }

    public void setAvailabilities(List<AvailabilityEntity> availabilities) {
        this.availabilities = availabilities;
    }

    public List<AppointmentEntity> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<AppointmentEntity> appointments) {
        this.appointments = appointments;
    }
}
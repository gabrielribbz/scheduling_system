package com.example.projetoJAVA_BE.services;

import com.example.projetoJAVA_BE.domain.AppointmentEntity;
import com.example.projetoJAVA_BE.domain.ClientEntity;
import com.example.projetoJAVA_BE.domain.ProviderEntity;
import com.example.projetoJAVA_BE.domain.ServiceEntity;
import com.example.projetoJAVA_BE.dtos.AppointmentDTO;
import com.example.projetoJAVA_BE.repositories.AppointmentRepository;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private ProviderService providerService;
    @Autowired
    private ClientService clientService;
    @Autowired
    private ServiceService serviceService;

    public AppointmentEntity findById(Integer id) {
        Optional<AppointmentEntity> obj = appointmentRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Agendamento não encontrado! ID: " + id));
    }

    public List<AppointmentEntity> findAll() {
        return appointmentRepository.findAll();
    }

    public AppointmentEntity create(@Valid AppointmentDTO objDTO) {
        return appointmentRepository.save(newAppointment(objDTO));
    }

    public AppointmentEntity update(Integer id, @Valid AppointmentDTO objDTO) {
        objDTO.setId(id);
        AppointmentEntity oldObj = findById(id);
        oldObj = newAppointment(objDTO);
        return appointmentRepository.save(oldObj);
    }

    public void delete(Integer id) {
        findById(id);
        appointmentRepository.deleteById(id);
    }

    private AppointmentEntity newAppointment(AppointmentDTO obj) {
        ProviderEntity provider = providerService.findById(obj.getProvider());
        ClientEntity client = clientService.findById(obj.getClient());
        ServiceEntity service = serviceService.findById(obj.getService());

        AppointmentEntity appointment = new AppointmentEntity();
        if (obj.getId() != null) {
            appointment.setId(obj.getId());
        }

        appointment.setProvider(provider);
        appointment.setClient(client);
        appointment.setService(service);
        appointment.setAppointmentDateTime(obj.getAppointmentDateTime());
        return appointment;
    }
}
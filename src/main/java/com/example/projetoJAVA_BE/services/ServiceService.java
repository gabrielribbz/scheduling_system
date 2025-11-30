package com.example.projetoJAVA_BE.services;

import com.example.projetoJAVA_BE.domain.ServiceEntity;
import com.example.projetoJAVA_BE.dtos.ServiceDTO;
import com.example.projetoJAVA_BE.repositories.ServiceRepository;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceService {

    @Autowired
    private ServiceRepository serviceRepository;

    public ServiceEntity findById(Integer id) {
        Optional<ServiceEntity> obj = serviceRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Serviço não encontrado! ID: " + id));
    }

    public List<ServiceEntity> findAll() {
        return serviceRepository.findAll();
    }

    public ServiceEntity create(@Valid ServiceDTO objDTO) {
        objDTO.setId(null);
        ServiceEntity newObj = new ServiceEntity();
        newObj.setId(null);
        newObj.setName(objDTO.getName());
        newObj.setDuration(objDTO.getDuration());
        newObj.setPrice(objDTO.getPrice());
        return serviceRepository.save(newObj);
    }

    public ServiceEntity update(Integer id, @Valid ServiceDTO objDTO) {
        objDTO.setId(id);
        ServiceEntity oldObj = findById(id);
        oldObj.setName(objDTO.getName());
        oldObj.setDuration(objDTO.getDuration());
        oldObj.setPrice(objDTO.getPrice());
        return serviceRepository.save(oldObj);
    }

    public void delete(Integer id) {
        findById(id);
        serviceRepository.deleteById(id);
    }
}
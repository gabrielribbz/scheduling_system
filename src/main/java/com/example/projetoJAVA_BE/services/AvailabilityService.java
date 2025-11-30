package com.example.projetoJAVA_BE.services;

import com.example.projetoJAVA_BE.domain.AvailabilityEntity;
import com.example.projetoJAVA_BE.domain.ProviderEntity;
import com.example.projetoJAVA_BE.dtos.AvailabilityDTO;
import com.example.projetoJAVA_BE.repositories.AvailabilityRepository;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AvailabilityService {

    @Autowired
    private AvailabilityRepository availabilityRepository;
    @Autowired
    private ProviderService providerService;

    public AvailabilityEntity findById(Integer id) {
        Optional<AvailabilityEntity> obj = availabilityRepository.findById(id);
        return obj.orElseThrow(() -> new ObjectNotFoundException("Disponibilidade não encontrada! ID: " + id));
    }

    public List<AvailabilityEntity> findAll() {
        return availabilityRepository.findAll();
    }

    public AvailabilityEntity create(@Valid AvailabilityDTO objDTO) {
        objDTO.setId(null);
        ProviderEntity provider = providerService.findById(objDTO.getProvider());
        AvailabilityEntity newObj = new AvailabilityEntity();
        newObj.setId(null);
        newObj.setProvider(provider);
        newObj.setDayOfWeek(objDTO.getDayOfWeek());
        newObj.setStartTime(objDTO.getStartTime());
        newObj.setEndTime(objDTO.getEndTime());
        return availabilityRepository.save(newObj);
    }

    public AvailabilityEntity update(Integer id, @Valid AvailabilityDTO objDTO) {
        objDTO.setId(id);
        findById(id);
        ProviderEntity provider = providerService.findById(objDTO.getProvider());
        AvailabilityEntity oldObj = new AvailabilityEntity();
        oldObj.setId(id);
        oldObj.setProvider(provider);
        oldObj.setDayOfWeek(objDTO.getDayOfWeek());
        oldObj.setStartTime(objDTO.getStartTime());
        oldObj.setEndTime(objDTO.getEndTime());
        return availabilityRepository.save(oldObj);
    }

    public void delete(Integer id) {
        findById(id);
        availabilityRepository.deleteById(id);
    }
}
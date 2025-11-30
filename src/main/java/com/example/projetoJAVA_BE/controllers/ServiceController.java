package com.example.projetoJAVA_BE.controllers;

import com.example.projetoJAVA_BE.domain.ServiceEntity;
import com.example.projetoJAVA_BE.dtos.ServiceDTO;
import com.example.projetoJAVA_BE.services.ServiceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/services")
public class ServiceController {

    @Autowired
    private ServiceService serviceService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<ServiceDTO> findById(@PathVariable Integer id) {
        ServiceEntity obj = serviceService.findById(id);
        ServiceDTO objDTO = new ServiceDTO(obj);
        return ResponseEntity.ok().body(objDTO);
    }

    @GetMapping
    public ResponseEntity<List<ServiceDTO>> findAll() {
        List<ServiceEntity> list = serviceService.findAll();
        List<ServiceDTO> listDTO = list.stream()
                .map(obj -> new ServiceDTO(obj))
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @PostMapping
    public ResponseEntity<ServiceDTO> create(@Valid @RequestBody ServiceDTO objDTO) {
        ServiceEntity newObj = serviceService.create(objDTO);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(newObj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ServiceDTO> update(@PathVariable Integer id, @Valid @RequestBody ServiceDTO objDTO) {
        ServiceEntity obj = serviceService.update(id, objDTO);
        ServiceDTO newObjDTO = new ServiceDTO(obj);
        return ResponseEntity.ok().body(newObjDTO);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        serviceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
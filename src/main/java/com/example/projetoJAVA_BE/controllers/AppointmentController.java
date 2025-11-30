package com.example.projetoJAVA_BE.controllers;

import com.example.projetoJAVA_BE.domain.AppointmentEntity;
import com.example.projetoJAVA_BE.dtos.AppointmentDTO;
import com.example.projetoJAVA_BE.services.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<AppointmentDTO> findById(@PathVariable Integer id) {
        AppointmentEntity obj = appointmentService.findById(id);
        return ResponseEntity.ok().body(new AppointmentDTO(obj));
    }

    @GetMapping
    public ResponseEntity<List<AppointmentDTO>> findAll() {
        List<AppointmentEntity> list = appointmentService.findAll();
        List<AppointmentDTO> listDTO = list.stream()
                .map(AppointmentDTO::new)
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @PostMapping
    public ResponseEntity<AppointmentDTO> create(@Valid @RequestBody AppointmentDTO objDTO) {
        AppointmentEntity newObj = appointmentService.create(objDTO);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(newObj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<AppointmentDTO> update(@PathVariable Integer id, @Valid @RequestBody AppointmentDTO objDTO) {
        AppointmentEntity obj = appointmentService.update(id, objDTO);
        return ResponseEntity.ok().body(new AppointmentDTO(obj));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        appointmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
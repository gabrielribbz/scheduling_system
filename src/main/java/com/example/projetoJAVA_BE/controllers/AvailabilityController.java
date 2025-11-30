package com.example.projetoJAVA_BE.controllers;

import com.example.projetoJAVA_BE.domain.AvailabilityEntity;
import com.example.projetoJAVA_BE.dtos.AvailabilityDTO;
import com.example.projetoJAVA_BE.services.AvailabilityService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/availabilities")
public class AvailabilityController {

    @Autowired
    private AvailabilityService availabilityService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<AvailabilityDTO> findById(@PathVariable Integer id) {
        AvailabilityEntity obj = availabilityService.findById(id);
        AvailabilityDTO objDTO = new AvailabilityDTO(obj);
        return ResponseEntity.ok().body(objDTO);
    }

    @GetMapping
    public ResponseEntity<List<AvailabilityDTO>> findAll() {
        List<AvailabilityEntity> list = availabilityService.findAll();
        List<AvailabilityDTO> listDTO = list.stream()
                .map(obj -> new AvailabilityDTO(obj))
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @PostMapping
    public ResponseEntity<AvailabilityDTO> create(@Valid @RequestBody AvailabilityDTO objDTO) {
        AvailabilityEntity newObj = availabilityService.create(objDTO);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(newObj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<AvailabilityDTO> update(@PathVariable Integer id, @Valid @RequestBody AvailabilityDTO objDTO) {
        AvailabilityEntity obj = availabilityService.update(id, objDTO);
        AvailabilityDTO newObjDTO = new AvailabilityDTO(obj);
        return ResponseEntity.ok().body(newObjDTO);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        availabilityService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
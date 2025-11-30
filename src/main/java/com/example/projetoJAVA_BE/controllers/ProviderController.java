package com.example.projetoJAVA_BE.controllers;

import com.example.projetoJAVA_BE.domain.ProviderEntity;
import com.example.projetoJAVA_BE.dtos.ProviderDTO;
import com.example.projetoJAVA_BE.services.ProviderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/providers")
public class ProviderController {

    @Autowired
    private ProviderService providerService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<ProviderDTO> findById(@PathVariable Integer id) {
        ProviderEntity obj = providerService.findById(id);
        ProviderDTO objDTO = new ProviderDTO(obj);
        return ResponseEntity.ok().body(objDTO);
    }

    @GetMapping
    public ResponseEntity<List<ProviderDTO>> findAll() {
        List<ProviderEntity> list = providerService.findAll();
        List<ProviderDTO> listDTO = list.stream()
                .map(obj -> new ProviderDTO(obj))
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listDTO);
    }

    @PostMapping
    public ResponseEntity<ProviderDTO> create(@Valid @RequestBody ProviderDTO objDTO) {
        ProviderEntity newObj = providerService.create(objDTO);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(newObj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ProviderDTO> update(@PathVariable Integer id, @Valid @RequestBody ProviderDTO objDTO) {
        ProviderEntity obj = providerService.update(id, objDTO);
        ProviderDTO newObjDTO = new ProviderDTO(obj);
        return ResponseEntity.ok().body(newObjDTO);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        providerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
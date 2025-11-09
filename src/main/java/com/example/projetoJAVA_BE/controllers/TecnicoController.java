package com.example.projetoJAVA_BE.controllers;

import com.example.projetoJAVA_BE.domain.TecnicoEntity;
import com.example.projetoJAVA_BE.dtos.TecnicoDTO;
// CORREÇÃO: Importar o SERVIÇO, não o Controller
import com.example.projetoJAVA_BE.services.TecnicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/tecnicos") // Endpoint base
// NOME DA CLASSE ALTERADO
public class TecnicoController {

    // CORREÇÃO: Injetar o SERVICE
    @Autowired
    private TecnicoService tecnicoService;

    /**
     * Endpoint READ (R do CRUD) - Buscar por ID
     * GET /tecnicos/1
     */
    @GetMapping(value = "/{id}")
    public ResponseEntity<TecnicoDTO> findById(@PathVariable Integer id) {
        // 1. Service busca a Entidade
        TecnicoEntity obj = tecnicoService.findById(id);

        // 2. Converte a Entidade para DTO (para não mostrar a senha)
        TecnicoDTO objDTO = new TecnicoDTO(obj);

        // 3. Retorna o DTO
        return ResponseEntity.ok().body(objDTO);
    }

    /**
     * Endpoint READ (R do CRUD) - Buscar Todos
     * GET /tecnicos
     */
    @GetMapping
    public ResponseEntity<List<TecnicoDTO>> findAll() {
        // 1. Service busca a Lista de Entidades
        List<TecnicoEntity> list = tecnicoService.findAll();

        // 2. Converte a Lista de Entidades para Lista de DTOs
        List<TecnicoDTO> listDTO = list.stream()
                .map(obj -> new TecnicoDTO(obj))
                .collect(Collectors.toList());
        // 3. Retorna a Lista de DTOs
        return ResponseEntity.ok().body(listDTO);
    }

    /**
     * Endpoint CREATE (C do CRUD)
     * POST /tecnicos
     */
    @PostMapping
    public ResponseEntity<TecnicoDTO> create(@Valid @RequestBody TecnicoDTO objDTO) {
        // 1. Service recebe o DTO, aplica a lógica e salva a Entidade
        TecnicoEntity newObj = tecnicoService.create(objDTO);

        // 2. Pega a URI do novo objeto criado (boa prática REST)
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(newObj.getId()).toUri();

        // 3. Retorna 201 Created
        return ResponseEntity.created(uri).build();
    }

    /**
     * Endpoint UPDATE (U do CRUD)
     * PUT /tecnicos/1
     */
    @PutMapping(value = "/{id}")
    public ResponseEntity<TecnicoDTO> update(@PathVariable Integer id, @Valid @RequestBody TecnicoDTO objDTO) {
        // 1. Service atualiza os dados no banco
        TecnicoEntity obj = tecnicoService.update(id, objDTO);

        // 2. Converte a Entidade atualizada para DTO
        TecnicoDTO newObjDTO = new TecnicoDTO(obj);

        // 3. Retorna o DTO atualizado
        return ResponseEntity.ok().body(newObjDTO);
    }

    /**
     * Endpoint DELETE (D do CRUD)
     * DELETE /tecnicos/1
     */
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        tecnicoService.delete(id);
        // Retorna uma resposta 204 No Content (sem corpo)
        return ResponseEntity.noContent().build();
    }
}
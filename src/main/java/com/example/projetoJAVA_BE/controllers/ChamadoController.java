// path: src/main/java/com/example/projetoJAVA_BE/controllers/ChamadoController.java
package com.example.projetoJAVA_BE.controllers;

import com.example.projetoJAVA_BE.domain.ChamadoEntity;
import com.example.projetoJAVA_BE.repositories.ChamadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/chamados")
public class ChamadoController {

    @Autowired
    private ChamadoRepository repository;

    @GetMapping(value = "/{id}")
    public ResponseEntity<ChamadoEntity> findById(@PathVariable Integer id) { // MUDOU para <Chamado>
        Optional<ChamadoEntity> obj = repository.findById(id);

        if (obj.isPresent()) {
            return ResponseEntity.ok().body(obj.get()); // MUDOU para retornar o objeto diretamente
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<ChamadoEntity>> findAll() { // MUDOU para <List<Chamado>>
        List<ChamadoEntity> list = repository.findAll();
        return ResponseEntity.ok().body(list); // MUDOU para retornar a lista diretamente
    }
}
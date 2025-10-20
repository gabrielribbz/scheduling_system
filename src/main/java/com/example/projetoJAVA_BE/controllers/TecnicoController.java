// path: src/main/java/com/example/projetoJAVA_BE/controllers/TecnicoController.java
package com.example.projetoJAVA_BE.controllers;

import com.example.projetoJAVA_BE.domain.TecnicoEntity;
import com.example.projetoJAVA_BE.repositories.TecnicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/tecnicos")
public class TecnicoController {

    @Autowired
    private TecnicoRepository repository;

    @GetMapping(value = "/{id}")
    public ResponseEntity<TecnicoEntity> findById(@PathVariable Integer id) {
        Optional<TecnicoEntity> obj = repository.findById(id);

        if (obj.isPresent()) {
            return ResponseEntity.ok().body(obj.get());
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<List<TecnicoEntity>> findAll() {
        List<TecnicoEntity> list = repository.findAll();
        return ResponseEntity.ok().body(list);
    }
}
package com.example.personas.controller;

import com.example.personas.model.persona;
import com.example.personas.repo.repository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/personas")
public class PersonaApiController {

    private final repository repo;

    public PersonaApiController(repository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<persona> listar() {
        return repo.findAll();
    }

    @PostMapping
    public persona crear(@RequestBody persona p) {
        p.setId(null);
        return repo.save(p);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}

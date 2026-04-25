package com.tecsup.lab04.controller;

import com.tecsup.lab04.model.Curso;
import com.tecsup.lab04.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    @Autowired
    private CursoRepository repo;

    @GetMapping
    public List<Curso> listar() { return repo.findAll(); }

    @PostMapping
    public ResponseEntity<Curso> guardar(@RequestBody Curso c) {
        return ResponseEntity.status(201).body(repo.save(c));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.status(404).body("No existe");
        repo.deleteById(id);
        return ResponseEntity.ok("Eliminado");
    }
}
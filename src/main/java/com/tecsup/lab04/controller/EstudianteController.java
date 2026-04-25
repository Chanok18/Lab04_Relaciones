package com.tecsup.lab04.controller;

import com.tecsup.lab04.model.Curso;
import com.tecsup.lab04.model.Estudiante;
import com.tecsup.lab04.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService service;
    @GetMapping
    public List<Estudiante> listar() { return service.listar(); }

    @PostMapping
    public ResponseEntity<Estudiante> guardar(@RequestBody Estudiante e) {
        return ResponseEntity.status(201).body(service.guardar(e));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        Estudiante e = service.obtener(id);
        if (e == null) return ResponseEntity.status(404).body("Estudiante no encontrado");
        return ResponseEntity.ok(e);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (service.obtener(id) == null) return ResponseEntity.status(404).body("No existe");
        service.eliminar(id);
        return ResponseEntity.ok("Eliminado correctamente");
    }

    @PostMapping("/{id}/cursos/{cursoId}")
    public ResponseEntity<?> agregarCurso(@PathVariable Long id, @PathVariable Long cursoId) {
        Estudiante e = service.agregarCurso(id, cursoId);
        if (e == null) return ResponseEntity.status(404).body("Estudiante o curso no encontrado");
        return ResponseEntity.ok(e);
    }

    @DeleteMapping("/{id}/cursos/{cursoId}")
    public ResponseEntity<?> quitarCurso(@PathVariable Long id, @PathVariable Long cursoId) {
        Estudiante e = service.quitarCurso(id, cursoId);
        if (e == null) return ResponseEntity.status(404).body("Estudiante no encontrado");
        return ResponseEntity.ok(e);
    }

    @GetMapping("/{id}/cursos")
    public ResponseEntity<?> listarCursos(@PathVariable Long id) {
        List<Curso> cursos = service.listarCursos(id);
        if (cursos == null) return ResponseEntity.status(404).body("Estudiante no encontrado");
        return ResponseEntity.ok(cursos);
    }
}
package com.tecsup.lab04.controller;


import com.tecsup.lab04.model.Usuario;
import com.tecsup.lab04.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @GetMapping
    public List<Usuario> listar() { return service.listar(); }

    @PostMapping
    public ResponseEntity<Usuario> guardar(@RequestBody Usuario u) {
        return ResponseEntity.status(201).body(service.guardar(u));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(@PathVariable Long id) {
        Usuario u = service.obtener(id);
        if (u == null) return ResponseEntity.status(404).body("Usuario no encontrado");
        return ResponseEntity.ok(u);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (service.obtener(id) == null) return ResponseEntity.status(404).body("No existe");
        service.eliminar(id);
        return ResponseEntity.ok("Eliminado correctamente");
    }
}
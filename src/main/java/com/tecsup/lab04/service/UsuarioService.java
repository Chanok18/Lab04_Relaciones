package com.tecsup.lab04.service;


import com.tecsup.lab04.model.Usuario;
import com.tecsup.lab04.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository repo;

    public List<Usuario> listar() { return repo.findAll(); }

    public Usuario guardar(Usuario u) { return repo.save(u); }

    public Usuario obtener(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void eliminar(Long id) { repo.deleteById(id); }
}

package com.tecsup.lab04.service;

import com.tecsup.lab04.model.Curso;
import com.tecsup.lab04.model.Estudiante;
import com.tecsup.lab04.repository.CursoRepository;
import com.tecsup.lab04.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepo;

    @Autowired
    private CursoRepository cursoRepo;

    public List<Estudiante> listar() { return estudianteRepo.findAll(); }

    public Estudiante guardar(Estudiante e) { return estudianteRepo.save(e); }

    public Estudiante obtener(Long id) {
        return estudianteRepo.findById(id).orElse(null);
    }

    public void eliminar(Long id) { estudianteRepo.deleteById(id); }

    public Estudiante agregarCurso(Long estudianteId, Long cursoId) {
        Estudiante e = obtener(estudianteId);
        if (e == null) return null;
        Curso c = cursoRepo.findById(cursoId).orElse(null);
        if (c == null) return null;

        // Validar que no se repita la inscripción
        boolean yaInscrito = e.getCursos().stream()
                .anyMatch(curso -> curso.getId().equals(cursoId));
        if (!yaInscrito) {
            e.getCursos().add(c);
            estudianteRepo.save(e);
        }
        return e;
    }

    public Estudiante quitarCurso(Long estudianteId, Long cursoId) {
        Estudiante e = obtener(estudianteId);
        if (e == null) return null;
        e.getCursos().removeIf(c -> c.getId().equals(cursoId));
        return estudianteRepo.save(e);
    }

    public List<Curso> listarCursos(Long estudianteId) {
        Estudiante e = obtener(estudianteId);
        if (e == null) return null;
        return e.getCursos();
    }
}
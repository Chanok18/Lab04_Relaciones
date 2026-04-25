package com.tecsup.lab04.repository;


import com.tecsup.lab04.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {}
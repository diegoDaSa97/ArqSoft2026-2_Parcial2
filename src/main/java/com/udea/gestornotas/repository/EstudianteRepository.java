package com.udea.gestornotas.repository;

import com.udea.gestornotas.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EstudianteRepository
        extends JpaRepository<Estudiante, Long> {

    Optional<Estudiante> findByCedula(String cedula);
}
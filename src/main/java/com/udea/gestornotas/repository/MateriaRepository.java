package com.udea.gestornotas.repository;

import com.udea.gestornotas.entity.Materia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MateriaRepository
        extends JpaRepository<Materia, Long> {

    Optional<Materia> findByCodigo(String codigo);
}
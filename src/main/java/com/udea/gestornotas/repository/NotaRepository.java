package com.udea.gestornotas.repository;

import com.udea.gestornotas.entity.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotaRepository
        extends JpaRepository<Nota, Long> {

    List<Nota> findByEstudiante_Cedula(String cedula);
}
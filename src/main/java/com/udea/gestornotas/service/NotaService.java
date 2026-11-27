
package com.udea.gestornotas.service;

import com.udea.gestornotas.dto.*;
import com.udea.gestornotas.entity.*;
import com.udea.gestornotas.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;

@Service
public class NotaService {

    private final NotaRepository notaRepository;
    private final EstudianteRepository estudianteRepository;
    private final MateriaRepository materiaRepository;

    public NotaService(
            NotaRepository notaRepository,
            EstudianteRepository estudianteRepository,
            MateriaRepository materiaRepository) {

        this.notaRepository = notaRepository;
        this.estudianteRepository = estudianteRepository;
        this.materiaRepository = materiaRepository;
    }

    // CONSULTAR NOTAS DE UN ESTUDIANTE POR CEDULA
    @Transactional(readOnly = true)
    public EstudianteNotasResponse consultarNotas(String cedula) {

        Estudiante estudiante = estudianteRepository
                .findByCedula(cedula)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Estudiante no encontrado con cedula: " + cedula
                ));

        List<NotaResponse> notas = notaRepository
                .findByEstudiante_Cedula(cedula)
                .stream()
                .map(nota -> new NotaResponse(
                        nota.getMateria().getNombre(),
                        nota.getMateria().getCodigo(),
                        nota.getPeriodo(),
                        nota.getDescripcion(),
                        nota.getValor()
                ))
                .toList();

        return new EstudianteNotasResponse(
                estudiante.getCedula(),
                estudiante.getNombres(),
                estudiante.getApellidos(),
                notas
        );
    }

    // REGISTRAR UNA NOTA
    @Transactional
    public NotaResponse registrarNota(NotaRequest request) {

        // Verificar que exista el estudiante
        Estudiante estudiante = estudianteRepository
                .findByCedula(request.cedula())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Estudiante no encontrado con cedula: "
                                + request.cedula()
                ));

        // Verificar que exista la materia
        Materia materia = materiaRepository
                .findByCodigo(request.codigoMateria())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Materia no encontrada con codigo: "
                                + request.codigoMateria()
                ));

        // Crear la nota
        Nota nota = new Nota();

        nota.setEstudiante(estudiante);
        nota.setMateria(materia);
        nota.setPeriodo(request.periodo());
        nota.setDescripcion(request.descripcion());
        nota.setValor(request.valor());

        // Guardar en PostgreSQL
        Nota guardada = notaRepository.save(nota);

        // Retornar respuesta
        return new NotaResponse(
                guardada.getMateria().getNombre(),
                guardada.getMateria().getCodigo(),
                guardada.getPeriodo(),
                guardada.getDescripcion(),
                guardada.getValor()
        );
    }
}

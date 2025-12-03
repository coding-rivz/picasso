package com.estendil.picasso.participante;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteServiceImpl implements EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteServiceImpl(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    @Override
    public List<Estudiante> obtenerPorTipo(TipoParticipacion tipo) {
        return estudianteRepository.findByTipoParticipacion(tipo);
    }

    @Override
    public Estudiante obtenerPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
    }

    @Transactional
    @Override
    public void actualizarCalificacion(Long idEstudiante, double total) {
        Estudiante estudiante = obtenerPorId(idEstudiante);
        estudiante.setCalificacionTotal(total);
        estudianteRepository.save(estudiante);
    }

    @Override
    public Estudiante guardar(Estudiante estudiante) {
        // Siempre asegurar que la calificación inicial sea 0
        estudiante.setCalificacionTotal(0);
        return estudianteRepository.save(estudiante);
    }

}
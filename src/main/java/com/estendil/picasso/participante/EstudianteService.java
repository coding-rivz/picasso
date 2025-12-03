package com.estendil.picasso.participante;

import java.util.List;

public interface EstudianteService {

    List<Estudiante> obtenerPorTipo(TipoParticipacion tipo);

    Estudiante obtenerPorId(Long id);

    void actualizarCalificacion(Long idEstudiante, double total);

    Estudiante guardar(Estudiante estudiante);
}
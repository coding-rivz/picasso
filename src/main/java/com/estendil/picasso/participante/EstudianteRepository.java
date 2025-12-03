package com.estendil.picasso.participante;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    List<Estudiante> findByTipoParticipacion(TipoParticipacion tipo);
}
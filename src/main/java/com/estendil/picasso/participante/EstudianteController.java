package com.estendil.picasso.participante;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
@CrossOrigin(origins = "*")
public class EstudianteController {

    private final EstudianteService estudianteService;

    public EstudianteController(EstudianteService estudianteService) {
        this.estudianteService = estudianteService;
    }

    // -----------------------------------------------------------
    // 1. Obtener estudiantes filtrados por tipo
    // GET /estudiantes?tipoParticipacion=ACRILICA
    // -----------------------------------------------------------
    @GetMapping
    public List<Estudiante> obtenerPorTipo(
            @RequestParam("tipoParticipacion") TipoParticipacion tipoParticipacion) {
        return estudianteService.obtenerPorTipo(tipoParticipacion);
    }

    // -----------------------------------------------------------
    // 2. Enviar calificación
    // POST /estudiantes/calificar
    // Body: criterio1=7&criterio2=8&criterio3=9&estudianteId=1
    // -----------------------------------------------------------
    @PostMapping("/calificar")
    public String calificar(
            @RequestParam("estudianteId") Long estudianteId,
            @RequestParam("criterio1") double criterio1,
            @RequestParam("criterio2") double criterio2,
            @RequestParam("criterio3") double criterio3
    ) {

        double total = criterio1 + criterio2 + criterio3;

        estudianteService.actualizarCalificacion(estudianteId, total);

        return "Calificación enviada correctamente";
    }

    @PostMapping("/guardar-estudiante")
    public ResponseEntity<Estudiante> crearEstudiante(@RequestBody Estudiante estudiante) {
        Estudiante guardado = estudianteService.guardar(estudiante);
        return ResponseEntity.ok(guardado);
    }
}
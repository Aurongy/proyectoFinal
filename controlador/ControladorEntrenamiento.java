package com.cog.atletas.controlador;

import com.cog.atletas.dto.EntrenamientoDto;
import com.cog.atletas.servicio.ServicioEntrenamiento;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atletas/{atletaId}/entrenamientos")
public class ControladorEntrenamiento {
    private final ServicioEntrenamiento servicio;

    public ControladorEntrenamiento(ServicioEntrenamiento servicio) { this.servicio = servicio; }

    @PostMapping
    public ResponseEntity<EntrenamientoDto> crear(@PathVariable Long atletaId, @RequestBody EntrenamientoDto dto) {
        dto.setAtletaId(atletaId);
        EntrenamientoDto creado = servicio.crear(dto);
        return ResponseEntity.status(201).body(creado);
    }

    @GetMapping
    public ResponseEntity<List<EntrenamientoDto>> listar(@PathVariable Long atletaId) {
        return ResponseEntity.ok(servicio.listarPorAtleta(atletaId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long atletaId, @PathVariable Long id) {
        servicio.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
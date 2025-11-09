package com.cog.atletas.controlador;

import com.cog.atletas.dto.PlanillaDto;
import com.cog.atletas.servicio.ServicioPlanilla;
import com.cog.atletas.entidades.PlanillaPago;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/planilla")
public class ControladorPlanilla {
    private final ServicioPlanilla servicio;

    public ControladorPlanilla(ServicioPlanilla servicio) { this.servicio = servicio; }

    @PostMapping("/calcular")
    public ResponseEntity<PlanillaDto> calcular(@RequestBody PlanillaDto dto) {
        PlanillaDto resultado = servicio.calcular(dto.getAtletaId(), dto.getYear(), dto.getMonth(), dto.getCantidadEntrenamientos(), dto.getBonificacionExtranjero().intValue(), dto.getBonificacionMejora().intValue());
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/procesar")
    public ResponseEntity<PlanillaPago> procesar(@RequestBody PlanillaDto dto) {
        PlanillaPago guardada = servicio.procesar(dto);
        return ResponseEntity.status(201).body(guardada);
    }
}
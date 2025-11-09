package com.cog.atletas.controlador;

import com.cog.atletas.dto.AtletaDto;
import com.cog.atletas.servicio.ServicioAtleta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atletas")
public class ControladorAtleta {

    @Autowired
    private ServicioAtleta servicio;

    @PostMapping
    public AtletaDto crear(@RequestBody AtletaDto dto) {
        return servicio.crear(dto);
    }

    @GetMapping
    public List<AtletaDto> listar() {
        return servicio.listar(); // ✅ corregido
    }
}

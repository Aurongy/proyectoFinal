package com.cog.atletas.servicio;
import com.cog.atletas.dto.EntrenamientoDto;
import com.cog.atletas.entidades.Atleta;
import com.cog.atletas.entidades.Entrenamiento;
import com.cog.atletas.repositorio.EntrenamientoRepositorio;
import com.cog.atletas.repositorio.AtletaRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicioEntrenamiento {
    private final EntrenamientoRepositorio repo;
    private final AtletaRepositorio atletaRepo;

    public ServicioEntrenamiento(EntrenamientoRepositorio repo, AtletaRepositorio atletaRepo) {
        this.repo = repo; this.atletaRepo = atletaRepo;
    }

    public EntrenamientoDto crear(EntrenamientoDto dto) {
        Atleta atleta = atletaRepo.findById(dto.getAtletaId()).orElseThrow(() -> new RuntimeException("Atleta no encontrado"));
        Entrenamiento e = Entrenamiento.builder()
                .atleta(atleta)
                .fecha(dto.getFecha())
                .tipo(Enum.valueOf(com.cog.atletas.entidades.TrainingType.class, dto.getTipo()))
                .valorRendimiento(dto.getValorRendimiento())
                .unidad(dto.getUnidad())
                .ubicacion(Enum.valueOf(com.cog.atletas.entidades.LocationType.class, dto.getUbicacion()))
                .pais(dto.getPais())
                .observaciones(dto.getObservaciones())
                .build();
        Entrenamiento guardado = repo.save(e);
        dto.setId(guardado.getId());
        return dto;
    }

    public List<EntrenamientoDto> listarPorAtleta(Long atletaId) {
        return repo.findByAtletaId(atletaId).stream().map(e -> EntrenamientoDto.builder()
                .id(e.getId())
                .atletaId(e.getAtleta().getId())
                .fecha(e.getFecha())
                .tipo(e.getTipo().name())
                .valorRendimiento(e.getValorRendimiento())
                .unidad(e.getUnidad())
                .ubicacion(e.getUbicacion().name())
                .pais(e.getPais())
                .observaciones(e.getObservaciones())
                .build()).collect(Collectors.toList());
    }

    public void eliminar(Long id) { repo.deleteById(id); }
}
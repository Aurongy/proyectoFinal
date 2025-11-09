package com.cog.atletas.servicio;

import com.cog.atletas.dto.AtletaDto;
import com.cog.atletas.entidades.Atleta;
import com.cog.atletas.mapper.AtletaMapper;
import com.cog.atletas.repositorio.AtletaRepositorio; // 🔹 Importante
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicioAtleta {

    @Autowired
    private AtletaRepositorio atletaRepositorio; // 🔹 Aquí es donde se usa

    public AtletaDto crear(AtletaDto dto) {
        Atleta atleta = AtletaMapper.toEntity(dto);
        atleta = atletaRepositorio.save(atleta);
        return AtletaMapper.toDto(atleta);
    }

    public List<AtletaDto> listar() {
        return atletaRepositorio.findAll()
                .stream()
                .map(AtletaMapper::toDto)
                .collect(Collectors.toList());
    }
}

package com.cog.atletas.mapper;

import com.cog.atletas.dto.AtletaDto;
import com.cog.atletas.entidades.Atleta;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AtletaMapper {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    // 🔹 De DTO → Entidad
    public static Atleta toEntity(AtletaDto dto) {
        Atleta atleta = new Atleta();
        atleta.setId(dto.getId());
        atleta.setNombre(dto.getNombre());
        atleta.setEdad(dto.getEdad());
        atleta.setDisciplina(dto.getDisciplina());
        atleta.setDepartamento(dto.getDepartamento());
        atleta.setNacionalidad(dto.getNacionalidad());

        // ✅ Convertir String → LocalDate
        atleta.setFechaIngreso(
                (dto.getFechaIngreso() != null && !dto.getFechaIngreso().isEmpty())
                        ? LocalDate.parse(dto.getFechaIngreso(), FORMATO_FECHA)
                        : null
        );

        return atleta;
    }

    // 🔹 De Entidad → DTO
    public static AtletaDto toDto(Atleta atleta) {
        AtletaDto dto = new AtletaDto();
        dto.setId(atleta.getId());
        dto.setNombre(atleta.getNombre());
        dto.setEdad(atleta.getEdad());
        dto.setDisciplina(atleta.getDisciplina());
        dto.setDepartamento(atleta.getDepartamento());
        dto.setNacionalidad(atleta.getNacionalidad());

        // ✅ Convertir LocalDate → String
        dto.setFechaIngreso(
                atleta.getFechaIngreso() != null
                        ? atleta.getFechaIngreso().format(FORMATO_FECHA)
                        : null
        );

        return dto;
    }
}

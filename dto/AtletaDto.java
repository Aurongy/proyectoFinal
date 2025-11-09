package com.cog.atletas.dto;

import lombok.Data;

@Data
public class AtletaDto {
    private Long id;
    private String nombre;
    private int edad;
    private String disciplina;
    private String departamento;
    private String nacionalidad;
    private String fechaIngreso; // en formato yyyy-MM-dd
}
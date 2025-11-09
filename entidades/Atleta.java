package com.cog.atletas.entidades;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "atletas")
@Data
public class Atleta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private int edad;
    private String disciplina;
    private String departamento;
    private String nacionalidad;

    private LocalDate fechaIngreso;
}

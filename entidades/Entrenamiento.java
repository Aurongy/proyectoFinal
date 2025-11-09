package com.cog.atletas.entidades;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "entrenamiento")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Entrenamiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "atleta_id")
    private Atleta atleta;

    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private TrainingType tipo;

    private BigDecimal valorRendimiento; // tiempo, peso, distancia
    private String unidad; // s, kg, m

    @Enumerated(EnumType.STRING)
    private LocationType ubicacion;

    private String pais;
    private String observaciones;
}
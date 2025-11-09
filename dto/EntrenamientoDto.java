package com.cog.atletas.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EntrenamientoDto {
    private Long id;
    private Long atletaId;
    private LocalDateTime fecha;
    private String tipo;
    private BigDecimal valorRendimiento;
    private String unidad;
    private String ubicacion;
    private String pais;
    private String observaciones;
}
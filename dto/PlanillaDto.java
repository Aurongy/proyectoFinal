package com.cog.atletas.dto;

import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanillaDto {
    private Long atletaId;
    private Integer year;
    private Integer month;
    private BigDecimal montoBase;
    private Integer cantidadEntrenamientos;
    private BigDecimal bonificacionExtranjero;
    private BigDecimal bonificacionMejora;
    private BigDecimal totalPagado;
}
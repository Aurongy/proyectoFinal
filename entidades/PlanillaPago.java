package com.cog.atletas.entidades;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "planilla_pago")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanillaPago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "atleta_id")
    private Atleta atleta;

    private Integer year;
    private Integer month;

    private BigDecimal montoBase;
    private Integer cantidadEntrenamientos;
    private BigDecimal bonificacionExtranjero;
    private BigDecimal bonificacionMejora;
    private BigDecimal totalPagado;

    private LocalDateTime procesadoEn;
}


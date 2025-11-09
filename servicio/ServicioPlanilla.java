package com.cog.atletas.servicio;

import com.cog.atletas.dto.PlanillaDto;
import com.cog.atletas.entidades.PlanillaPago;
import com.cog.atletas.entidades.Atleta;
import com.cog.atletas.repositorio.PlanillaRepositorio;
import com.cog.atletas.repositorio.AtletaRepositorio;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class ServicioPlanilla {
    private final PlanillaRepositorio repo;
    private final AtletaRepositorio atletaRepo;

    // Valores configurables (podrían moverse a application.yml)
    private final BigDecimal MONTO_BASE = BigDecimal.valueOf(1000);
    private final BigDecimal P_POR_ENTRENAMIENTO = BigDecimal.valueOf(20);
    private final BigDecimal BONO_EXTRANJERO = BigDecimal.valueOf(10);
    private final BigDecimal BONO_MEJORA = BigDecimal.valueOf(50);

    public ServicioPlanilla(PlanillaRepositorio repo, AtletaRepositorio atletaRepo) { this.repo = repo; this.atletaRepo = atletaRepo; }

    public PlanillaDto calcular(Long atletaId, Integer year, Integer month, int cantidadEntrenamientos, int cantidadExtranjero, int mejoras) {
        BigDecimal pagoEntrenamientos = P_POR_ENTRENAMIENTO.multiply(BigDecimal.valueOf(cantidadEntrenamientos));
        BigDecimal bonoExtr = BONO_EXTRANJERO.multiply(BigDecimal.valueOf(cantidadExtranjero));
        BigDecimal bonoMej = BONO_MEJORA.multiply(BigDecimal.valueOf(mejoras));
        BigDecimal total = MONTO_BASE.add(pagoEntrenamientos).add(bonoExtr).add(bonoMej);

        return PlanillaDto.builder()
                .atletaId(atletaId)
                .year(year)
                .month(month)
                .montoBase(MONTO_BASE)
                .cantidadEntrenamientos(cantidadEntrenamientos)
                .bonificacionExtranjero(bonoExtr)
                .bonificacionMejora(bonoMej)
                .totalPagado(total)
                .build();
    }

    public PlanillaPago procesar(PlanillaDto dto) {
        Atleta atleta = atletaRepo.findById(dto.getAtletaId()).orElseThrow(() -> new RuntimeException("Atleta no encontrado"));
        PlanillaPago p = PlanillaPago.builder()
                .atleta(atleta)
                .year(dto.getYear())
                .month(dto.getMonth())
                .montoBase(dto.getMontoBase())
                .cantidadEntrenamientos(dto.getCantidadEntrenamientos())
                .bonificacionExtranjero(dto.getBonificacionExtranjero())
                .bonificacionMejora(dto.getBonificacionMejora())
                .totalPagado(dto.getTotalPagado())
                .procesadoEn(LocalDateTime.now())
                .build();
        return repo.save(p);
    }
}
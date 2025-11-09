package com.cog.atletas.repositorio;

import com.cog.atletas.entidades.PlanillaPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlanillaRepositorio extends JpaRepository<PlanillaPago, Long> {
    Optional<PlanillaPago> findByAtletaIdAndYearAndMonth(Long atletaId, Integer year, Integer month);
    List<PlanillaPago> findByAtletaId(Long atletaId);
}
package com.cog.atletas.repositorio;

import com.cog.atletas.entidades.Entrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EntrenamientoRepositorio extends JpaRepository<Entrenamiento, Long> {
    List<Entrenamiento> findByAtletaId(Long atletaId);
    List<Entrenamiento> findByAtletaIdAndFechaBetween(Long atletaId, LocalDateTime desde, LocalDateTime hasta);
}
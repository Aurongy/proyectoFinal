package com.cog.atletas.repositorio;

import com.cog.atletas.entidades.Atleta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AtletaRepositorio extends JpaRepository<Atleta, Long> {
    List<Atleta> findByDisciplina(String disciplina);
    List<Atleta> findByDepartamento(String departamento);
}
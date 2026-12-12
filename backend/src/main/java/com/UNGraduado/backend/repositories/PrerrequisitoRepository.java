package com.UNGraduado.backend.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.UNGraduado.backend.models.Prerrequisito;
import com.UNGraduado.backend.models.PrerrequisitoId;

public interface PrerrequisitoRepository extends JpaRepository<Prerrequisito, PrerrequisitoId> {

    @Query("""
        SELECT DISTINCT p
        FROM Prerrequisito p
        JOIN FETCH p.materia m
        JOIN FETCH p.prerrequisito prereq
        WHERE p.id.idPlan = :idPlan
        """)
    List<Prerrequisito> findByPlan(@Param("idPlan") Integer idPlan);

     @Query("""
        SELECT p
        FROM Prerrequisito p
        JOIN FETCH p.materia m
        JOIN FETCH p.prerrequisito prereq
        WHERE m.idMateria = :idMateria
        """)
    List<Prerrequisito> findIncomingByMateria(@Param("idMateria") Integer idMateria);

    @Query("""
        SELECT p
        FROM Prerrequisito p
        JOIN FETCH p.materia m
        JOIN FETCH p.prerrequisito prereq
        WHERE prereq.idMateria = :idMateria
        """)
    List<Prerrequisito> findOutgoingByMateria(@Param("idMateria") Integer idMateria);
}
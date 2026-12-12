package com.UNGraduado.backend.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.UNGraduado.backend.models.Materia;


public interface MateriaRepository extends JpaRepository<Materia, Integer> {

    // Materias asociadas a un plan de estudio específico
    @Query("""
        SELECT mp.materia
        FROM MateriaPorPlan mp
        WHERE mp.planEstudio.idPlan = :idPlan
        """)
    List<Materia> findByPlan(@Param("idPlan") Integer idPlan);
}
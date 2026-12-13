package com.UNGraduado.backend;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.UNGraduado.backend.datastructures.KahnSemesterCalculator;
import com.UNGraduado.backend.datastructures.KahnSemesterCalculator.SemesterPlan;
import com.UNGraduado.backend.models.Materia;
import com.UNGraduado.backend.models.PlanEstudio;
import com.UNGraduado.backend.models.Prerrequisito;

class KahnSemesterCalculatorTest {

    @Test
    void calculatesSemestersWhenMateriaIdsCollideInTheHashTable() {
        PlanEstudio plan = new PlanEstudio();
        plan.setIdPlan(1);
        Materia first = new Materia(1, "Primera", 3);
        Materia second = new Materia(4, "Segunda", 3);
        Materia third = new Materia(7, "Tercera", 3);
        List<Materia> materias = List.of(first, second, third);
        List<Prerrequisito> prerrequisitos = List.of(
                new Prerrequisito(plan, second, first),
                new Prerrequisito(plan, third, second));

        KahnSemesterCalculator.SemesterPlan result =
                new KahnSemesterCalculator().calcularSemestresMinimos(materias, prerrequisitos, 2);

        assertEquals(3, result.getMinSemesters());
        assertFalse(result.hasCycle());
    }
}

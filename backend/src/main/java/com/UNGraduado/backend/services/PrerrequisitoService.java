package com.UNGraduado.backend.services;

import java.util.List;

import com.UNGraduado.backend.models.Prerrequisito;

public interface PrerrequisitoService{
    Prerrequisito crear(Integer idPlan, Integer idMateria, Integer idPrerrequisito);
    void eliminar(Integer idPlan, Integer idMateria, Integer idPrerrequisito);
    List<Prerrequisito> listarPorPlan(Integer idPlan);
    List<Prerrequisito> listarEntrantesPorMateria(Integer idMateria);
    List<Prerrequisito> listarSalientesPorMateria(Integer idMateria);
}

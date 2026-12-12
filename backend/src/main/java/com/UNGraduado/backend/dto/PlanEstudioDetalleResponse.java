package com.UNGraduado.backend.dto;

import java.util.List;

public class PlanEstudioDetalleResponse {
    private final Integer idPlan;
    private final String nomPlan;
    private final String descripcion;
    private final List<MateriaDTO> materias;

    public PlanEstudioDetalleResponse(Integer idPlan, String nomPlan, String descripcion, List<MateriaDTO> materias) {
        this.idPlan = idPlan;
        this.nomPlan = nomPlan;
        this.descripcion = descripcion;
        this.materias = materias;
    }

    public Integer getIdPlan() {
        return idPlan;
    }

    public String getNomPlan() {
        return nomPlan;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public List<MateriaDTO> getMaterias() {
        return materias;
    }
}
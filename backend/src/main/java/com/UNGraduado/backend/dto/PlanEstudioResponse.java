package com.UNGraduado.backend.dto;

public class PlanEstudioResponse {
    private final Integer idPlan;
    private final String nomPlan;
    private final String descripcion;

    public PlanEstudioResponse(Integer idPlan, String nomPlan, String descripcion) {
        this.idPlan = idPlan;
        this.nomPlan = nomPlan;
        this.descripcion = descripcion;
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
}
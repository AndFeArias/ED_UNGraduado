package com.UNGraduado.backend.dto;

public class PrerrequisitoRequest {
    private Integer idPlan;
    private Integer idMateria;
    private Integer idPrerrequisito;

    public Integer getIdPlan() {
        return idPlan;
    }

    public void setIdPlan(Integer idPlan) {
        this.idPlan = idPlan;
    }

    public Integer getIdMateria() {
        return idMateria;
    }

    public void setIdMateria(Integer idMateria) {
        this.idMateria = idMateria;
    }

    public Integer getIdPrerrequisito() {
        return idPrerrequisito;
    }

    public void setIdPrerrequisito(Integer idPrerrequisito) {
        this.idPrerrequisito = idPrerrequisito;
    }
}
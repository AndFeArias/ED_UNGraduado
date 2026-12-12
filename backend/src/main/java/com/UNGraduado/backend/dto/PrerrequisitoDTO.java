package com.UNGraduado.backend.dto;

public class PrerrequisitoDTO {
    private final Integer idPlan;
    private final Integer idMateria;
    private final String nomMateria;
    private final Integer idPrerrequisito;
    private final String nomPrerrequisito;

    public PrerrequisitoDTO(
            Integer idPlan, Integer idMateria, String nomMateria,
            Integer idPrerrequisito, String nomPrerrequisito) {
        this.idPlan = idPlan;
        this.idMateria = idMateria;
        this.nomMateria = nomMateria;
        this.idPrerrequisito = idPrerrequisito;
        this.nomPrerrequisito = nomPrerrequisito;
    }

    public Integer getIdPlan() {
        return idPlan;
    }

    public Integer getIdMateria() {
        return idMateria;
    }

    public String getNomMateria() {
        return nomMateria;
    }

    public Integer getIdPrerrequisito() {
        return idPrerrequisito;
    }

    public String getNomPrerrequisito() {
        return nomPrerrequisito;
    }
}
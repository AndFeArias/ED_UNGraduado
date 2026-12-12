package com.UNGraduado.backend.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PrerrequisitoId implements Serializable {

    @Column(name = "idPlan", nullable = false)
    private Integer idPlan;

    @Column(name = "idMateria", nullable = false)
    private Integer idMateria;

    @Column(name = "idPrerrequisito", nullable = false)
    private Integer idPrerrequisito;

    public PrerrequisitoId() {
    }

    public PrerrequisitoId(Integer idPlan, Integer idMateria, Integer idPrerrequisito) {
        this.idPlan = idPlan;
        this.idMateria = idMateria;
        this.idPrerrequisito = idPrerrequisito;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof PrerrequisitoId that)) return false;
        return Objects.equals(idPlan, that.idPlan)
                && Objects.equals(idMateria, that.idMateria)
                && Objects.equals(idPrerrequisito, that.idPrerrequisito);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPlan, idMateria, idPrerrequisito);
    }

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

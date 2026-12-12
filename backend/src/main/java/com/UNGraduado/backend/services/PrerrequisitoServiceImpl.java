package com.UNGraduado.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.UNGraduado.backend.exceptions.ResourceNotFoundException;
import com.UNGraduado.backend.models.Materia;
import com.UNGraduado.backend.models.MateriaPorPlanId;
import com.UNGraduado.backend.models.PlanEstudio;
import com.UNGraduado.backend.models.Prerrequisito;
import com.UNGraduado.backend.models.PrerrequisitoId;
import com.UNGraduado.backend.repositories.MateriaPorPlanRepository;
import com.UNGraduado.backend.repositories.MateriaRepository;
import com.UNGraduado.backend.repositories.PlanEstudioRepository;
import com.UNGraduado.backend.repositories.PrerrequisitoRepository;

@Service
public class PrerrequisitoServiceImpl implements PrerrequisitoService {

    private final PrerrequisitoRepository prerrequisitoRepository;
    private final MateriaRepository materiaRepository;
    private final PlanEstudioRepository planEstudioRepository;
    private final MateriaPorPlanRepository materiaPorPlanRepository;

    public PrerrequisitoServiceImpl(PrerrequisitoRepository prerrequisitoRepository,
                                   MateriaRepository materiaRepository,
                                   PlanEstudioRepository planEstudioRepository,
                                   MateriaPorPlanRepository materiaPorPlanRepository) {
        this.prerrequisitoRepository = prerrequisitoRepository;
        this.materiaRepository = materiaRepository;
        this.planEstudioRepository = planEstudioRepository;
        this.materiaPorPlanRepository = materiaPorPlanRepository;
    }

    @Override
    @Transactional
    public Prerrequisito crear(Integer idPlan, Integer idMateria, Integer idPrerrequisito) {
        if (idPlan == null || idMateria == null || idPrerrequisito == null) {
            throw new IllegalArgumentException("Los ids del plan, materia y prerrequisito son obligatorios.");
        }
        if (idMateria.equals(idPrerrequisito)) {
            throw new IllegalArgumentException("Una materia no puede ser prerrequisito de si misma.");
        }

        PlanEstudio plan = planEstudioRepository.findById(idPlan)
                .orElseThrow(() -> new ResourceNotFoundException("Plan de estudio no encontrado con id " + idPlan));
        Materia materia = materiaRepository.findById(idMateria)
                .orElseThrow(() -> new ResourceNotFoundException("Materia no encontrada con id " + idMateria));
        Materia prerrequisito = materiaRepository.findById(idPrerrequisito)
                .orElseThrow(() -> new ResourceNotFoundException("Materia prerrequisito no encontrada con id " + idPrerrequisito));

        if (!materiaPorPlanRepository.existsById(new MateriaPorPlanId(idPlan, idMateria))
                || !materiaPorPlanRepository.existsById(new MateriaPorPlanId(idPlan, idPrerrequisito))) {
            throw new IllegalArgumentException("La materia y su prerrequisito deben pertenecer al plan.");
        }

        PrerrequisitoId id = new PrerrequisitoId(idPlan, idMateria, idPrerrequisito);
        if (prerrequisitoRepository.existsById(id)) {
            throw new IllegalArgumentException("El prerrequisito ya existe para la materia.");
        }

        Prerrequisito nuevoPrerrequisito = new Prerrequisito(plan, materia, prerrequisito);
        return prerrequisitoRepository.save(nuevoPrerrequisito);
    }

    @Override
    @Transactional
    public void eliminar(Integer idPlan, Integer idMateria, Integer idPrerrequisito) {
        PrerrequisitoId id = new PrerrequisitoId(idPlan, idMateria, idPrerrequisito);
        if (!prerrequisitoRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se encontro el prerrequisito solicitado.");
        }
        prerrequisitoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prerrequisito> listarPorPlan(Integer idPlan) {
        return prerrequisitoRepository.findByPlan(idPlan);
    }

     @Override
    @Transactional(readOnly = true)
    public List<Prerrequisito> listarEntrantesPorMateria(Integer idMateria) {
        validarMateriaExiste(idMateria);
        return prerrequisitoRepository.findIncomingByMateria(idMateria);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Prerrequisito> listarSalientesPorMateria(Integer idMateria) {
        validarMateriaExiste(idMateria);
        return prerrequisitoRepository.findOutgoingByMateria(idMateria);
    }

    private void validarMateriaExiste(Integer idMateria) {
        if (!materiaRepository.existsById(idMateria)) {
            throw new ResourceNotFoundException("Materia no encontrada con id " + idMateria);
        }
    }
}

package com.UNGraduado.backend.controllers;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.UNGraduado.backend.dto.PrerrequisitoDTO;
import com.UNGraduado.backend.dto.PrerrequisitoRequest;
import com.UNGraduado.backend.exceptions.ResourceNotFoundException;
import com.UNGraduado.backend.models.Materia;
import com.UNGraduado.backend.models.Prerrequisito;
import com.UNGraduado.backend.services.PlanEstudioService;
import com.UNGraduado.backend.services.PrerrequisitoService;

@RestController
@RequestMapping("/api/prerrequisitos")
public class PrerrequisitoController {

    private final PrerrequisitoService prerrequisitoService;
    private final PlanEstudioService planEstudioService;

    public PrerrequisitoController(PrerrequisitoService prerrequisitoService,
                                  PlanEstudioService planEstudioService) {
        this.prerrequisitoService = prerrequisitoService;
        this.planEstudioService = planEstudioService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrerrequisitoDTO crearPrerrequisito(@RequestBody PrerrequisitoRequest request) {
        Prerrequisito prerrequisito = prerrequisitoService.crear(
                request.getIdPlan(), request.getIdMateria(), request.getIdPrerrequisito());
        return toDto(prerrequisito);
    }

    @GetMapping("/plan/{planId}")
    public List<PrerrequisitoDTO> listarPorPlan(@PathVariable Integer planId) {
        validarPlan(planId);
        return prerrequisitoService.listarPorPlan(planId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/materia/{idMateria}/entrantes")
    public List<PrerrequisitoDTO> prerrequisitosEntrantes(@PathVariable Integer idMateria) {
        return prerrequisitoService.listarEntrantesPorMateria(idMateria).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @GetMapping("/materia/{idMateria}/salientes")
    public List<PrerrequisitoDTO> prerrequisitosSalientes(@PathVariable Integer idMateria) {
        return prerrequisitoService.listarSalientesPorMateria(idMateria).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
    
    
    @DeleteMapping("/{planId}/{idMateria}/{idPrerrequisito}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarPrerrequisito(
            @PathVariable Integer planId,
            @PathVariable Integer idMateria,
            @PathVariable Integer idPrerrequisito) {
        prerrequisitoService.eliminar(planId, idMateria, idPrerrequisito);
    }

    private void validarPlan(Integer idPlan) {
        if (planEstudioService.obtenerPorId(idPlan) == null) {
            throw new ResourceNotFoundException("Plan de estudio no encontrado con id " + idPlan);
        }
    }

    private PrerrequisitoDTO toDto(Prerrequisito prerrequisito) {
        Materia materia = prerrequisito.getMateria();
        Materia prereq = prerrequisito.getPrerrequisito();
        Integer idMateria = materia != null ? materia.getIdMateria() : null;
        Integer idPrerrequisito = prereq != null ? prereq.getIdMateria() : null;
        String nomMateria = materia != null ? materia.getNomMateria() : null;
        String nomPrerrequisito = prereq != null ? prereq.getNomMateria() : null;
        return new PrerrequisitoDTO(
                prerrequisito.getId().getIdPlan(), idMateria, nomMateria, idPrerrequisito, nomPrerrequisito);
    }
}
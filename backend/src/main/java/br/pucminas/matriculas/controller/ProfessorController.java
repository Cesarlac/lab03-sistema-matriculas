package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.AlunoMatriculadoResponse;
import br.pucminas.matriculas.dto.DisciplinaResponse;
import br.pucminas.matriculas.service.DisciplinaService;
import br.pucminas.matriculas.service.MatriculaService;
import java.util.List;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Funcionalidades do professor: consultar os alunos matriculados em suas disciplinas. */
@RestController
@RequestMapping("/api/professor")
public class ProfessorController {

    private final DisciplinaService disciplinaService;
    private final MatriculaService matriculaService;

    public ProfessorController(DisciplinaService disciplinaService, MatriculaService matriculaService) {
        this.disciplinaService = disciplinaService;
        this.matriculaService = matriculaService;
    }

    @GetMapping("/disciplinas")
    public List<DisciplinaResponse> minhasDisciplinas(@AuthenticationPrincipal Jwt jwt) {
        return disciplinaService.listarPorProfessor(jwt.getClaimAsString("id")).stream().map(DisciplinaResponse::de).toList();
    }

    @GetMapping("/disciplinas/{id}/alunos")
    public List<AlunoMatriculadoResponse> alunosMatriculados(@AuthenticationPrincipal Jwt jwt, @PathVariable String id) {
        return matriculaService.listarAlunosPorDisciplina(jwt.getClaimAsString("id"), id);
    }
}

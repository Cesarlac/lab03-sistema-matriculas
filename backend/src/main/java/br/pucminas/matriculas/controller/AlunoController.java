package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.DisciplinaOfertadaResponse;
import br.pucminas.matriculas.dto.MatriculaRequest;
import br.pucminas.matriculas.dto.MatriculaResponse;
import br.pucminas.matriculas.dto.PeriodoResponse;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.service.MatriculaService;
import br.pucminas.matriculas.service.PeriodoMatriculaService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

/** Funcionalidades do aluno. O aluno é identificado pelo token (claim "id"). */
@RestController
@RequestMapping("/api/aluno")
public class AlunoController {

    private final MatriculaService matriculaService;
    private final PeriodoMatriculaService periodoService;

    public AlunoController(MatriculaService matriculaService, PeriodoMatriculaService periodoService) {
        this.matriculaService = matriculaService;
        this.periodoService = periodoService;
    }

    @GetMapping("/periodo")
    public PeriodoResponse periodoAtual() {
        return PeriodoResponse.de(periodoService.buscarPeriodoAberto());
    }

    @GetMapping("/disciplinas")
    public List<DisciplinaOfertadaResponse> disciplinasOfertadas() {
        PeriodoMatricula periodo = periodoService.buscarPeriodoAberto();
        return periodoService.listarDisciplinasOfertadas(periodo);
    }

    @GetMapping("/matriculas")
    public List<MatriculaResponse> minhasMatriculas(@AuthenticationPrincipal Jwt jwt) {
        return matriculaService.listarPorAluno(alunoId(jwt)).stream().map(MatriculaResponse::de).toList();
    }

    @PostMapping("/matriculas")
    @ResponseStatus(HttpStatus.CREATED)
    public MatriculaResponse matricular(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody MatriculaRequest dados) {
        return MatriculaResponse.de(matriculaService.matricular(alunoId(jwt), dados.disciplinaId(), dados.tipo()));
    }

    @DeleteMapping("/matriculas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelar(@AuthenticationPrincipal Jwt jwt, @PathVariable String id) {
        matriculaService.cancelar(alunoId(jwt), id);
    }

    private String alunoId(Jwt jwt) {
        return jwt.getClaimAsString("id");
    }
}

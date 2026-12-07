package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.AlunoRequest;
import br.pucminas.matriculas.dto.CurriculoRequest;
import br.pucminas.matriculas.dto.CurriculoResponse;
import br.pucminas.matriculas.dto.CursoRequest;
import br.pucminas.matriculas.dto.DisciplinaOfertadaResponse;
import br.pucminas.matriculas.dto.DisciplinaRequest;
import br.pucminas.matriculas.dto.DisciplinaResponse;
import br.pucminas.matriculas.dto.PeriodoRequest;
import br.pucminas.matriculas.dto.PeriodoResponse;
import br.pucminas.matriculas.dto.ProfessorRequest;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.NotificacaoCobranca;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.service.AlunoService;
import br.pucminas.matriculas.service.CurriculoService;
import br.pucminas.matriculas.service.CursoService;
import br.pucminas.matriculas.service.DisciplinaService;
import br.pucminas.matriculas.service.PeriodoMatriculaService;
import br.pucminas.matriculas.service.ProfessorService;
import br.pucminas.matriculas.service.SistemaCobrancas;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/** Funcionalidades da secretaria. Acesso restrito ao perfil SECRETARIA (ver SecurityConfig). */
@RestController
@RequestMapping("/api/secretaria")
public class SecretariaController {

    private final CursoService cursoService;
    private final DisciplinaService disciplinaService;
    private final ProfessorService professorService;
    private final AlunoService alunoService;
    private final CurriculoService curriculoService;
    private final PeriodoMatriculaService periodoService;
    private final SistemaCobrancas sistemaCobrancas;

    public SecretariaController(CursoService cursoService, DisciplinaService disciplinaService,
                                ProfessorService professorService, AlunoService alunoService,
                                CurriculoService curriculoService, PeriodoMatriculaService periodoService,
                                SistemaCobrancas sistemaCobrancas) {
        this.cursoService = cursoService;
        this.disciplinaService = disciplinaService;
        this.professorService = professorService;
        this.alunoService = alunoService;
        this.curriculoService = curriculoService;
        this.periodoService = periodoService;
        this.sistemaCobrancas = sistemaCobrancas;
    }

    // ----- Cursos -----
    @GetMapping("/cursos")
    public List<Curso> listarCursos() { return cursoService.listar(); }

    @PostMapping("/cursos")
    @ResponseStatus(HttpStatus.CREATED)
    public Curso criarCurso(@Valid @RequestBody CursoRequest dados) { return cursoService.salvar(null, dados); }

    @PutMapping("/cursos/{id}")
    public Curso editarCurso(@PathVariable String id, @Valid @RequestBody CursoRequest dados) { return cursoService.salvar(id, dados); }

    @DeleteMapping("/cursos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerCurso(@PathVariable String id) { cursoService.remover(id); }

    // ----- Disciplinas -----
    @GetMapping("/disciplinas")
    public List<DisciplinaResponse> listarDisciplinas() {
        return disciplinaService.listar().stream().map(DisciplinaResponse::de).toList();
    }

    @PostMapping("/disciplinas")
    @ResponseStatus(HttpStatus.CREATED)
    public DisciplinaResponse criarDisciplina(@Valid @RequestBody DisciplinaRequest dados) {
        return DisciplinaResponse.de(disciplinaService.salvar(null, dados));
    }

    @PutMapping("/disciplinas/{id}")
    public DisciplinaResponse editarDisciplina(@PathVariable String id, @Valid @RequestBody DisciplinaRequest dados) {
        return DisciplinaResponse.de(disciplinaService.salvar(id, dados));
    }

    @DeleteMapping("/disciplinas/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerDisciplina(@PathVariable String id) { disciplinaService.remover(id); }

    // ----- Professores -----
    @GetMapping("/professores")
    public List<Professor> listarProfessores() { return professorService.listar(); }

    @PostMapping("/professores")
    @ResponseStatus(HttpStatus.CREATED)
    public Professor criarProfessor(@Valid @RequestBody ProfessorRequest dados) { return professorService.salvar(null, dados); }

    @PutMapping("/professores/{id}")
    public Professor editarProfessor(@PathVariable String id, @Valid @RequestBody ProfessorRequest dados) { return professorService.salvar(id, dados); }

    @DeleteMapping("/professores/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerProfessor(@PathVariable String id) { professorService.remover(id); }

    // ----- Alunos -----
    @GetMapping("/alunos")
    public List<Aluno> listarAlunos() { return alunoService.listar(); }

    @PostMapping("/alunos")
    @ResponseStatus(HttpStatus.CREATED)
    public Aluno criarAluno(@Valid @RequestBody AlunoRequest dados) { return alunoService.salvar(null, dados); }

    @PutMapping("/alunos/{id}")
    public Aluno editarAluno(@PathVariable String id, @Valid @RequestBody AlunoRequest dados) { return alunoService.salvar(id, dados); }

    @DeleteMapping("/alunos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerAluno(@PathVariable String id) { alunoService.remover(id); }

    // ----- Currículos -----
    @GetMapping("/curriculos")
    public List<CurriculoResponse> listarCurriculos() {
        return curriculoService.listar().stream().map(CurriculoResponse::de).toList();
    }

    @PostMapping("/curriculos")
    @ResponseStatus(HttpStatus.CREATED)
    public CurriculoResponse gerarCurriculo(@Valid @RequestBody CurriculoRequest dados) {
        return CurriculoResponse.de(curriculoService.gerar(dados));
    }

    @DeleteMapping("/curriculos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerCurriculo(@PathVariable String id) { curriculoService.remover(id); }

    // ----- Períodos de matrícula -----
    @GetMapping("/periodos")
    public List<PeriodoResponse> listarPeriodos() {
        return periodoService.listar().stream().map(PeriodoResponse::de).toList();
    }

    @PostMapping("/periodos")
    @ResponseStatus(HttpStatus.CREATED)
    public PeriodoResponse abrirPeriodo(@Valid @RequestBody PeriodoRequest dados) {
        return PeriodoResponse.de(periodoService.abrir(dados));
    }

    @GetMapping("/periodos/{id}/disciplinas")
    public List<DisciplinaOfertadaResponse> disciplinasDoPeriodo(@PathVariable String id) {
        return periodoService.listarDisciplinasOfertadas(periodoService.buscarPorId(id));
    }

    /** Encerra o período: disciplinas com 3+ alunos ficam ATIVAS, as demais são CANCELADAS. */
    @PostMapping("/periodos/{id}/encerrar")
    public List<DisciplinaOfertadaResponse> encerrarPeriodo(@PathVariable String id) {
        return periodoService.encerrar(id);
    }

    // ----- Sistema de cobranças -----

    /** Notificações enviadas ao sistema de cobranças (matrículas, cancelamentos e estornos). */
    @GetMapping("/cobrancas")
    public List<NotificacaoCobranca> listarCobrancas() {
        return sistemaCobrancas.listarNotificacoes();
    }
}

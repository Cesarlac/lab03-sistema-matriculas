package br.pucminas.matriculas.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import br.pucminas.matriculas.exception.NaoEncontradoException;
import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.enums.MotivoCobranca;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/** Regras da matrícula verificadas no MatriculaService, com os repositórios simulados pelo Mockito. */
class MatriculaServiceTest {

    private MatriculaRepository matriculaRepository;
    private DisciplinaRepository disciplinaRepository;
    private PeriodoMatriculaService periodoService;
    private SistemaCobrancas sistemaCobrancas;
    private MatriculaService service;

    private Aluno aluno;
    private Disciplina disciplina;
    private PeriodoMatricula periodo;

    @BeforeEach
    void setUp() {
        matriculaRepository = mock(MatriculaRepository.class);
        disciplinaRepository = mock(DisciplinaRepository.class);
        periodoService = mock(PeriodoMatriculaService.class);
        sistemaCobrancas = mock(SistemaCobrancas.class);
        AlunoService alunoService = mock(AlunoService.class);
        DisciplinaService disciplinaService = mock(DisciplinaService.class);
        service = new MatriculaService(matriculaRepository, disciplinaRepository, periodoService,
                alunoService, disciplinaService, sistemaCobrancas);

        aluno = new Aluno("Ana Ribeiro", "ana.ribeiro", "hash", "2026000002");
        aluno.setId("aluno-1");
        disciplina = new Disciplina("ES101", "Algoritmos e Estruturas de Dados", 4, null);
        disciplina.setId("disc-1");
        Curriculo curriculo = new Curriculo("2027/1");
        curriculo.adicionarDisciplina(disciplina);
        LocalDateTime agora = LocalDateTime.now();
        periodo = new PeriodoMatricula(curriculo, agora.minusDays(1), agora.plusDays(7));

        when(alunoService.buscarPorId("aluno-1")).thenReturn(aluno);
        when(disciplinaService.buscarPorId("disc-1")).thenReturn(disciplina);
        when(periodoService.buscarPeriodoAberto()).thenReturn(periodo);
        when(periodoService.estaAbertoAgora(periodo)).thenReturn(true);
        when(matriculaRepository.save(any(Matricula.class))).thenAnswer(chamada -> chamada.getArgument(0));
    }

    @Test
    void matriculaValidaESalvaENotificaOSistemaDeCobrancas() {
        Matricula matricula = service.matricular("aluno-1", "disc-1", TipoMatricula.OBRIGATORIA);

        assertThat(matricula.getStatus()).isEqualTo(StatusMatricula.ATIVA);
        assertThat(matricula.getSemestre()).isEqualTo("2027/1");
        verify(sistemaCobrancas).notificar(eq(aluno), eq("2027/1"), eq(MotivoCobranca.MATRICULA), eq(disciplina), anyList());
    }

    @Test
    void naoMatriculaForaDoPeriodo() {
        when(periodoService.estaAbertoAgora(periodo)).thenReturn(false);

        assertThatThrownBy(() -> service.matricular("aluno-1", "disc-1", TipoMatricula.OBRIGATORIA))
                .isInstanceOf(RegraDeNegocioException.class)
                .hasMessageContaining("Fora do período");
        verify(matriculaRepository, never()).save(any());
    }

    @Test
    void naoMatriculaEmDisciplinaForaDoCurriculo() {
        periodo.getCurriculo().removerDisciplina(disciplina);

        assertThatThrownBy(() -> service.matricular("aluno-1", "disc-1", TipoMatricula.OBRIGATORIA))
                .isInstanceOf(RegraDeNegocioException.class)
                .hasMessageContaining("currículo");
    }

    @Test
    void naoMatriculaDuasVezesNaMesmaDisciplina() {
        when(matriculaRepository.existsByAlunoAndDisciplinaAndPeriodoAndStatus(aluno, disciplina, periodo, StatusMatricula.ATIVA))
                .thenReturn(true);

        assertThatThrownBy(() -> service.matricular("aluno-1", "disc-1", TipoMatricula.OBRIGATORIA))
                .isInstanceOf(RegraDeNegocioException.class)
                .hasMessageContaining("já está matriculado");
    }

    @Test
    void respeitaOLimiteDe4ObrigatoriasE2Optativas() {
        when(matriculaRepository.countByAlunoAndPeriodoAndTipoAndStatus(aluno, periodo, TipoMatricula.OBRIGATORIA, StatusMatricula.ATIVA))
                .thenReturn(4L);
        when(matriculaRepository.countByAlunoAndPeriodoAndTipoAndStatus(aluno, periodo, TipoMatricula.OPTATIVA, StatusMatricula.ATIVA))
                .thenReturn(2L);

        assertThatThrownBy(() -> service.matricular("aluno-1", "disc-1", TipoMatricula.OBRIGATORIA))
                .hasMessageContaining("Limite de 4");
        assertThatThrownBy(() -> service.matricular("aluno-1", "disc-1", TipoMatricula.OPTATIVA))
                .hasMessageContaining("Limite de 2");
        verify(sistemaCobrancas, never()).notificar(any(), any(), any(), any(), anyList());
    }

    @Test
    void sexagesimoAlunoLotaADisciplinaEOProximoEhRecusado() {
        when(periodoService.contarMatriculados(disciplina, periodo)).thenReturn(59L);
        service.matricular("aluno-1", "disc-1", TipoMatricula.OBRIGATORIA);
        assertThat(disciplina.getStatus()).isEqualTo(StatusDisciplina.LOTADA);

        when(periodoService.contarMatriculados(disciplina, periodo)).thenReturn(60L);
        assertThatThrownBy(() -> service.matricular("aluno-1", "disc-1", TipoMatricula.OBRIGATORIA))
                .hasMessageContaining("60 alunos");
    }

    @Test
    void cancelamentoReabreDisciplinaLotadaENotificaOSistemaDeCobrancas() {
        disciplina.setStatus(StatusDisciplina.LOTADA);
        Matricula matricula = new Matricula(aluno, disciplina, periodo, TipoMatricula.OBRIGATORIA);
        matricula.setId("mat-1");
        when(matriculaRepository.findById("mat-1")).thenReturn(Optional.of(matricula));

        service.cancelar("aluno-1", "mat-1");

        assertThat(matricula.getStatus()).isEqualTo(StatusMatricula.CANCELADA);
        assertThat(disciplina.getStatus()).isEqualTo(StatusDisciplina.ABERTA);
        verify(sistemaCobrancas).notificar(eq(aluno), eq("2027/1"), eq(MotivoCobranca.CANCELAMENTO), eq(disciplina), anyList());
    }

    @Test
    void alunoNaoCancelaMatriculaDeOutroAluno() {
        Aluno outro = new Aluno("Pedro Alves", "pedro.alves", "hash", "2026000003");
        outro.setId("aluno-2");
        Matricula matricula = new Matricula(outro, disciplina, periodo, TipoMatricula.OBRIGATORIA);
        when(matriculaRepository.findById("mat-2")).thenReturn(Optional.of(matricula));

        assertThatThrownBy(() -> service.cancelar("aluno-1", "mat-2")).isInstanceOf(NaoEncontradoException.class);
    }

    @Test
    void professorSoVeAlunosDasSuasDisciplinas() {
        Professor helena = new Professor("Helena Duarte", "helena.duarte", "hash", "ES");
        helena.setId("prof-1");
        disciplina.setProfessor(helena);
        when(matriculaRepository.findByDisciplinaAndStatus(disciplina, StatusMatricula.ATIVA))
                .thenReturn(List.of(new Matricula(aluno, disciplina, periodo, TipoMatricula.OBRIGATORIA)));

        assertThat(service.listarAlunosPorDisciplina("prof-1", "disc-1"))
                .extracting(a -> a.nome()).containsExactly("Ana Ribeiro");
        assertThatThrownBy(() -> service.listarAlunosPorDisciplina("prof-2", "disc-1"))
                .isInstanceOf(NaoEncontradoException.class);
    }
}

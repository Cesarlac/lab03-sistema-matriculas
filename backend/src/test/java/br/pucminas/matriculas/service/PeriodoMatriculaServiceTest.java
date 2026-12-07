package br.pucminas.matriculas.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.NotificacaoCobranca;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.enums.MotivoCobranca;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

/** Encerramento do período: situação final das disciplinas e estorno no sistema de cobranças. */
class PeriodoMatriculaServiceTest {

    @Test
    void encerramentoCancelaDisciplinaComMenosDe3AlunosENotificaEstorno() {
        PeriodoMatriculaRepository periodoRepository = mock(PeriodoMatriculaRepository.class);
        MatriculaRepository matriculaRepository = mock(MatriculaRepository.class);
        SistemaCobrancas sistemaCobrancas = mock(SistemaCobrancas.class);
        PeriodoMatriculaService service = new PeriodoMatriculaService(periodoRepository, mock(CurriculoService.class),
                mock(DisciplinaRepository.class), matriculaRepository, sistemaCobrancas);

        Disciplina cheia = new Disciplina("ES101", "Algoritmos e Estruturas de Dados", 4, null);
        Disciplina vazia = new Disciplina("ES106", "Computação em Nuvem", 2, null);
        cheia.setId("disc-1");
        vazia.setId("disc-2");
        Curriculo curriculo = new Curriculo("2027/1");
        curriculo.adicionarDisciplina(cheia);
        curriculo.adicionarDisciplina(vazia);
        LocalDateTime agora = LocalDateTime.now();
        PeriodoMatricula periodo = new PeriodoMatricula(curriculo, agora.minusDays(7), agora.minusDays(1));
        periodo.setId("periodo-1");
        when(periodoRepository.findById("periodo-1")).thenReturn(Optional.of(periodo));

        Aluno ana = new Aluno("Ana Ribeiro", "ana.ribeiro", "hash", "2026000002");
        Matricula anaCheia = new Matricula(ana, cheia, periodo, TipoMatricula.OBRIGATORIA);
        Matricula anaVazia = new Matricula(ana, vazia, periodo, TipoMatricula.OPTATIVA);
        List<Matricula> daCheia = List.of(anaCheia,
                new Matricula(new Aluno(), cheia, periodo, TipoMatricula.OBRIGATORIA),
                new Matricula(new Aluno(), cheia, periodo, TipoMatricula.OBRIGATORIA));
        when(matriculaRepository.findByDisciplinaAndPeriodoAndStatus(cheia, periodo, StatusMatricula.ATIVA)).thenReturn(daCheia);
        when(matriculaRepository.findByDisciplinaAndPeriodoAndStatus(vazia, periodo, StatusMatricula.ATIVA)).thenReturn(List.of(anaVazia));
        when(matriculaRepository.findByAlunoAndPeriodoAndStatus(ana, periodo, StatusMatricula.ATIVA)).thenReturn(List.of(anaCheia, anaVazia));

        service.encerrar("periodo-1");

        assertThat(periodo.isEncerrado()).isTrue();
        assertThat(cheia.getStatus()).isEqualTo(StatusDisciplina.ATIVA);
        assertThat(vazia.getStatus()).isEqualTo(StatusDisciplina.CANCELADA);

        @SuppressWarnings("unchecked")
        ArgumentCaptor<List<Matricula>> cobradas = ArgumentCaptor.forClass(List.class);
        verify(sistemaCobrancas).notificar(eq(ana), eq("2027/1"), eq(MotivoCobranca.DISCIPLINA_CANCELADA), eq(vazia), cobradas.capture());
        assertThat(cobradas.getValue()).containsExactly(anaCheia);

        NotificacaoCobranca notificacao = new NotificacaoCobranca(ana, "2027/1", MotivoCobranca.DISCIPLINA_CANCELADA, vazia, cobradas.getValue());
        assertThat(notificacao.getDisciplinasCobradas()).containsExactly("ES101");
        assertThat(notificacao.getCreditosCobrados()).isEqualTo(4);
    }
}

package br.pucminas.matriculas.model;

import static org.assertj.core.api.Assertions.assertThat;

import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class RegrasDoDominioTest {

    @Test
    void alunoPodeTerNoMaximo4ObrigatoriasE2Optativas() {
        Aluno aluno = new Aluno();
        assertThat(aluno.podeMatricular(TipoMatricula.OBRIGATORIA, 3)).isTrue();
        assertThat(aluno.podeMatricular(TipoMatricula.OBRIGATORIA, 4)).isFalse();
        assertThat(aluno.podeMatricular(TipoMatricula.OPTATIVA, 1)).isTrue();
        assertThat(aluno.podeMatricular(TipoMatricula.OPTATIVA, 2)).isFalse();
    }

    @Test
    void disciplinaAceitaNoMaximo60Alunos() {
        Disciplina disciplina = new Disciplina();
        assertThat(disciplina.possuiVagas(59)).isTrue();
        assertThat(disciplina.possuiVagas(60)).isFalse();
    }

    @Test
    void disciplinaSoFicaAtivaComPeloMenos3Alunos() {
        Disciplina disciplina = new Disciplina();
        disciplina.definirSituacaoFinal(2);
        assertThat(disciplina.getStatus()).isEqualTo(StatusDisciplina.CANCELADA);
        disciplina.definirSituacaoFinal(3);
        assertThat(disciplina.getStatus()).isEqualTo(StatusDisciplina.ATIVA);
    }

    @Test
    void periodoSoEstaAbertoEntreAsDatasEEnquantoNaoEncerrado() {
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 1, 0, 0);
        PeriodoMatricula periodo = new PeriodoMatricula(null, inicio, inicio.plusDays(10));
        assertThat(periodo.estaAberto(inicio.minusMinutes(1))).isFalse();
        assertThat(periodo.estaAberto(inicio.plusDays(5))).isTrue();
        assertThat(periodo.estaAberto(inicio.plusDays(11))).isFalse();
        periodo.encerrar();
        assertThat(periodo.estaAberto(inicio.plusDays(5))).isFalse();
    }

    @Test
    void cancelarMatriculaMudaStatus() {
        Matricula matricula = new Matricula();
        matricula.cancelar();
        assertThat(matricula.getStatus()).isEqualTo(StatusMatricula.CANCELADA);
    }
}

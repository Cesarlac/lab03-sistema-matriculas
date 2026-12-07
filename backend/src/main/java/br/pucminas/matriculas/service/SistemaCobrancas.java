package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.NotificacaoCobranca;
import br.pucminas.matriculas.model.enums.MotivoCobranca;
import java.util.List;

/**
 * Interface com o sistema externo de cobranças. É notificado a cada matrícula, a cada cancelamento
 * e quando uma disciplina é cancelada no encerramento, com as disciplinas que o aluno deve pagar no semestre.
 */
public interface SistemaCobrancas {

    void notificar(Aluno aluno, String semestre, MotivoCobranca motivo, Disciplina disciplina,
                   List<Matricula> matriculasCobradas);

    /** Notificações enviadas, da mais recente para a mais antiga. */
    List<NotificacaoCobranca> listarNotificacoes();
}

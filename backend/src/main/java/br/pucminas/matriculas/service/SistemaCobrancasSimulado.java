package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.NotificacaoCobranca;
import br.pucminas.matriculas.model.enums.MotivoCobranca;
import br.pucminas.matriculas.repository.NotificacaoCobrancaRepository;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Implementação simulada do sistema de cobranças (o sistema real é externo).
 * Grava cada notificação no MongoDB, para a secretaria consultar, e registra no log.
 */
@Component
public class SistemaCobrancasSimulado implements SistemaCobrancas {

    private static final Logger log = LoggerFactory.getLogger(SistemaCobrancasSimulado.class);

    private final NotificacaoCobrancaRepository repository;

    public SistemaCobrancasSimulado(NotificacaoCobrancaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void notificar(Aluno aluno, String semestre, MotivoCobranca motivo, Disciplina disciplina,
                          List<Matricula> matriculasCobradas) {
        NotificacaoCobranca notificacao = repository.save(
                new NotificacaoCobranca(aluno, semestre, motivo, disciplina, matriculasCobradas));
        log.info("[COBRANÇA] {} - aluno {} ({}) - semestre {} - {} {} - cobrando {} crédito(s): {}",
                motivo, notificacao.getAlunoNome(), notificacao.getAlunoMatricula(), semestre,
                notificacao.getDisciplinaCodigo(), notificacao.getDisciplinaNome(),
                notificacao.getCreditosCobrados(), notificacao.getDisciplinasCobradas());
    }

    @Override
    public List<NotificacaoCobranca> listarNotificacoes() {
        return repository.findAllByOrderByDataHoraDesc();
    }
}

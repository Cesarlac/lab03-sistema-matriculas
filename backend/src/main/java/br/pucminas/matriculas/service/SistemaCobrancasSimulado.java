package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Matricula;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Implementação simulada do sistema de cobranças (o sistema real é externo).
 * Registra no log as disciplinas que serão cobradas do aluno no semestre.
 */
@Component
public class SistemaCobrancasSimulado implements SistemaCobrancas {

    private static final Logger log = LoggerFactory.getLogger(SistemaCobrancasSimulado.class);

    @Override
    public void notificarMatricula(Aluno aluno, String semestre, List<Matricula> matriculas) {
        String disciplinas = matriculas.stream()
                .map(m -> m.getDisciplina().getCodigo())
                .collect(Collectors.joining(", "));
        log.info("[COBRANÇA] Aluno {} ({}) - semestre {} - {} disciplina(s): {}",
                aluno.getNome(), aluno.getMatricula(), semestre, matriculas.size(), disciplinas);
    }
}

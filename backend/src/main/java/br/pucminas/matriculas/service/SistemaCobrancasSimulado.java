package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Matricula;
import java.util.List;
import org.springframework.stereotype.Component;

/** Implementação simulada do sistema de cobranças (o sistema real é externo). */
@Component
public class SistemaCobrancasSimulado implements SistemaCobrancas {

    @Override
    public void notificarMatricula(Aluno aluno, String semestre, List<Matricula> matriculas) {
        throw new UnsupportedOperationException("Não implementado");
    }
}

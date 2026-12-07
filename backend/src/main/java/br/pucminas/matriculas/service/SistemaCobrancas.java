package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Matricula;
import java.util.List;

/** Interface com o sistema externo de cobranças, notificado após a matrícula do aluno. */
public interface SistemaCobrancas {

    void notificarMatricula(Aluno aluno, String semestre, List<Matricula> matriculas);
}

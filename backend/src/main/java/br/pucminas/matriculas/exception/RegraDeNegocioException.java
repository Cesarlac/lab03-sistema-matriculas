package br.pucminas.matriculas.exception;

/** Violação de uma regra do sistema (ex.: disciplina lotada, período fechado). */
public class RegraDeNegocioException extends RuntimeException {

    public RegraDeNegocioException(String mensagem) {
        super(mensagem);
    }
}

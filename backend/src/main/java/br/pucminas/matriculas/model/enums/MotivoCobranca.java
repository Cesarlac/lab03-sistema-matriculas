package br.pucminas.matriculas.model.enums;

/** O que fez o sistema de cobranças ser notificado. */
public enum MotivoCobranca {
    /** O aluno se matriculou em uma disciplina. */
    MATRICULA,
    /** O aluno cancelou a matrícula em uma disciplina (estorno). */
    CANCELAMENTO,
    /** A disciplina foi cancelada no encerramento do período por ter menos de 3 alunos (estorno). */
    DISCIPLINA_CANCELADA
}

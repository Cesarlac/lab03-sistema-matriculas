package br.pucminas.matriculas.model.enums;

public enum StatusDisciplina {
    /** Recebendo matrículas durante o período de matrículas. */
    ABERTA,
    /** Atingiu o máximo de 60 alunos: não aceita novas matrículas. */
    LOTADA,
    /** Teve pelo menos 3 alunos ao final do período: vai ocorrer no semestre seguinte. */
    ATIVA,
    /** Teve menos de 3 alunos ao final do período. */
    CANCELADA
}

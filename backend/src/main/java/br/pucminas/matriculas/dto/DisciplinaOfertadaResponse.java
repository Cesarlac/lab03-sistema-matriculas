package br.pucminas.matriculas.dto;

import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.enums.StatusDisciplina;

/** Disciplina do currículo com a quantidade de matriculados e de vagas restantes. */
public record DisciplinaOfertadaResponse(String id, String codigo, String nome, int creditos, String curso,
                                         String professor, StatusDisciplina status, long matriculados, long vagas) {

    public static DisciplinaOfertadaResponse de(Disciplina d, long matriculados) {
        return new DisciplinaOfertadaResponse(d.getId(), d.getCodigo(), d.getNome(), d.getCreditos(),
                d.getCurso() == null ? null : d.getCurso().getNome(),
                d.getProfessor() == null ? null : d.getProfessor().getNome(),
                d.getStatus(), matriculados, Math.max(0, Disciplina.MAX_ALUNOS - matriculados));
    }
}

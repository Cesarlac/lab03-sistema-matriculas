package br.pucminas.matriculas.dto;

import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.enums.StatusDisciplina;

public record DisciplinaResponse(String id, String codigo, String nome, int creditos, String cursoId, String curso,
                                 String professorId, String professor, StatusDisciplina status) {

    public static DisciplinaResponse de(Disciplina d) {
        Curso curso = d.getCurso();
        Professor professor = d.getProfessor();
        return new DisciplinaResponse(d.getId(), d.getCodigo(), d.getNome(), d.getCreditos(),
                curso == null ? null : curso.getId(), curso == null ? null : curso.getNome(),
                professor == null ? null : professor.getId(), professor == null ? null : professor.getNome(),
                d.getStatus());
    }
}

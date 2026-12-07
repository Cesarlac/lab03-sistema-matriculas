package br.pucminas.matriculas.dto;

import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import java.time.LocalDateTime;

public record MatriculaResponse(String id, String disciplinaId, String codigo, String disciplina,
                                StatusDisciplina statusDisciplina, String semestre, TipoMatricula tipo,
                                StatusMatricula status, LocalDateTime dataMatricula) {

    public static MatriculaResponse de(Matricula m) {
        return new MatriculaResponse(m.getId(), m.getDisciplina().getId(), m.getDisciplina().getCodigo(),
                m.getDisciplina().getNome(),
                m.getSituacaoFinal() != null ? m.getSituacaoFinal() : m.getDisciplina().getStatus(),
                m.getSemestre(), m.getTipo(), m.getStatus(), m.getDataMatricula());
    }
}

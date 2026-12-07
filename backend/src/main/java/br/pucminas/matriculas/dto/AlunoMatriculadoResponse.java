package br.pucminas.matriculas.dto;

import br.pucminas.matriculas.model.enums.TipoMatricula;

public record AlunoMatriculadoResponse(String matriculaId, String alunoId, String nome, String matricula,
                                       TipoMatricula tipo, String semestre) {
}

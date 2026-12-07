package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.*;

public record DisciplinaRequest(@NotBlank String codigo, @NotBlank String nome, @Positive int creditos, @NotBlank String cursoId, String professorId) {
}

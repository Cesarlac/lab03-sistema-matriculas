package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.*;

public record CursoRequest(@NotBlank String nome, @Positive int creditos) {
}

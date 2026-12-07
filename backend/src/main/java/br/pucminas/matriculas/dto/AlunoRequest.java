package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.*;

public record AlunoRequest(@NotBlank String nome, @NotBlank String login, String senha, @NotBlank String matricula) {
}

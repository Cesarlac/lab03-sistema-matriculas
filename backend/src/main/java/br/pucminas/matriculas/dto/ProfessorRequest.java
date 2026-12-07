package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.*;

public record ProfessorRequest(@NotBlank String nome, @NotBlank String login, String senha, String departamento) {
}

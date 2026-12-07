package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.*;
import java.util.List;

public record CurriculoRequest(@NotBlank String semestre, @NotEmpty List<String> disciplinaIds) {
}

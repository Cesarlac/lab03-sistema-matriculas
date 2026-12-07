package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.*;
import br.pucminas.matriculas.model.enums.TipoMatricula;

public record MatriculaRequest(@NotBlank String disciplinaId, @NotNull TipoMatricula tipo) {
}

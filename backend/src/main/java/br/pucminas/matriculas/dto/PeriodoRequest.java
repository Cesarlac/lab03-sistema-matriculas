package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record PeriodoRequest(@NotBlank String curriculoId, @NotNull LocalDateTime dataInicio, @NotNull LocalDateTime dataFim) {
}

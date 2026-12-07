package br.pucminas.matriculas.dto;

import br.pucminas.matriculas.model.PeriodoMatricula;
import java.time.LocalDateTime;

public record PeriodoResponse(String id, String curriculoId, String semestre, LocalDateTime dataInicio,
                              LocalDateTime dataFim, boolean encerrado, boolean aberto) {

    public static PeriodoResponse de(PeriodoMatricula p) {
        return new PeriodoResponse(p.getId(), p.getCurriculo().getId(), p.getCurriculo().getSemestre(),
                p.getDataInicio(), p.getDataFim(), p.isEncerrado(), p.estaAberto(LocalDateTime.now()));
    }
}

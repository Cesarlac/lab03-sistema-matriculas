package br.pucminas.matriculas.dto;

import br.pucminas.matriculas.model.Curriculo;
import java.util.List;

public record CurriculoResponse(String id, String semestre, List<Item> disciplinas) {

    public record Item(String id, String codigo, String nome) {
    }

    public static CurriculoResponse de(Curriculo c) {
        return new CurriculoResponse(c.getId(), c.getSemestre(),
                c.getDisciplinas().stream().map(d -> new Item(d.getId(), d.getCodigo(), d.getNome())).toList());
    }
}

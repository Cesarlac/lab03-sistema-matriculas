package br.pucminas.matriculas.dto;

import br.pucminas.matriculas.model.enums.Perfil;

public record LoginResponse(String token, String id, String nome, String login, Perfil perfil) {
}

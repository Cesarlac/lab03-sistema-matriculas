package br.pucminas.matriculas.service;

import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Regras comuns ao cadastro de usuários (alunos e professores). */
final class UsuarioValidacoes {

    private UsuarioValidacoes() {
    }

    static void validarLoginDisponivel(UsuarioRepository repository, String login, String idAtual) {
        repository.findByLogin(login)
                .filter(existente -> !existente.getId().equals(idAtual))
                .ifPresent(existente -> {
                    throw new RegraDeNegocioException("Já existe um usuário com o login '" + login + "'");
                });
    }

    /** No cadastro a senha é obrigatória; na edição, senha em branco mantém a atual. */
    static String senhaParaSalvar(PasswordEncoder encoder, String novaSenha, String hashAtual) {
        if (novaSenha == null || novaSenha.isBlank()) {
            if (hashAtual == null) {
                throw new RegraDeNegocioException("Informe a senha");
            }
            return hashAtual;
        }
        if (novaSenha.length() < 6) {
            throw new RegraDeNegocioException("A senha deve ter pelo menos 6 caracteres");
        }
        return encoder.encode(novaSenha);
    }
}

package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService {

    private final UsuarioRepository usuarioRepository;

    public AutenticacaoService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /** Valida login e senha e retorna o usuário autenticado. */
    public Usuario login(String login, String senha) {
        throw new UnsupportedOperationException("Não implementado");
    }
}

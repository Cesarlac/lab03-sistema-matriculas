package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.LoginResponse;
import br.pucminas.matriculas.exception.CredenciaisInvalidasException;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AutenticacaoService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public AutenticacaoService(UsuarioRepository usuarioRepository,
                               PasswordEncoder passwordEncoder,
                               TokenService tokenService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenService = tokenService;
    }

    /** Valida login e senha. Se estiverem corretos, devolve o token JWT e os dados do usuário. */
    public LoginResponse login(String login, String senha) {
        Usuario usuario = usuarioRepository.findByLogin(login)
                .filter(u -> u.autenticar(senha, passwordEncoder))
                .orElseThrow(CredenciaisInvalidasException::new);
        String token = tokenService.gerarToken(usuario);
        return new LoginResponse(token, usuario.getId(), usuario.getNome(), usuario.getLogin(), usuario.getPerfil());
    }
}

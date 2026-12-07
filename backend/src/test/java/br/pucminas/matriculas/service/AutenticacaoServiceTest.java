package br.pucminas.matriculas.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import br.pucminas.matriculas.dto.LoginResponse;
import br.pucminas.matriculas.exception.CredenciaisInvalidasException;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.Secretaria;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.model.enums.Perfil;
import br.pucminas.matriculas.repository.UsuarioRepository;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

class AutenticacaoServiceTest {

    private final PasswordEncoder encoder = new BCryptPasswordEncoder();
    private UsuarioRepository repository;
    private AutenticacaoService service;

    @BeforeEach
    void setUp() {
        repository = mock(UsuarioRepository.class);
        TokenService tokenService = mock(TokenService.class);
        when(tokenService.gerarToken(any())).thenReturn("token-falso");
        service = new AutenticacaoService(repository, encoder, tokenService);
    }

    private void cadastrar(Usuario usuario) {
        when(repository.findByLogin(usuario.getLogin())).thenReturn(Optional.of(usuario));
    }

    @Test
    void loginComSenhaCorretaFuncionaParaOsTresPerfis() {
        cadastrar(new Aluno("Ana", "ana", encoder.encode("senha123"), "123"));
        cadastrar(new Professor("Bruno", "bruno", encoder.encode("senha123"), "ES"));
        cadastrar(new Secretaria("Carla", "carla", encoder.encode("senha123")));

        assertThat(service.login("ana", "senha123").perfil()).isEqualTo(Perfil.ALUNO);
        assertThat(service.login("bruno", "senha123").perfil()).isEqualTo(Perfil.PROFESSOR);
        LoginResponse resposta = service.login("carla", "senha123");
        assertThat(resposta.perfil()).isEqualTo(Perfil.SECRETARIA);
        assertThat(resposta.token()).isEqualTo("token-falso");
    }

    @Test
    void loginComSenhaErradaEhRecusado() {
        cadastrar(new Aluno("Ana", "ana", encoder.encode("senha123"), "123"));

        assertThatThrownBy(() -> service.login("ana", "errada"))
                .isInstanceOf(CredenciaisInvalidasException.class);
    }

    @Test
    void loginComUsuarioInexistenteEhRecusado() {
        when(repository.findByLogin("ninguem")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.login("ninguem", "senha123"))
                .isInstanceOf(CredenciaisInvalidasException.class);
    }
}

package br.pucminas.matriculas.config;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.Secretaria;
import br.pucminas.matriculas.repository.UsuarioRepository;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Cria um usuário de cada perfil (secretaria, professor e aluno) quando o banco está vazio,
 * para permitir o primeiro login. A senha vem da variável SENHA_INICIAL do arquivo .env.
 */
@Component
public class CargaInicialDeUsuarios implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(CargaInicialDeUsuarios.class);

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final String senhaInicial;

    public CargaInicialDeUsuarios(UsuarioRepository usuarioRepository,
                                  PasswordEncoder passwordEncoder,
                                  @Value("${app.seed.senha-inicial}") String senhaInicial) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.senhaInicial = senhaInicial;
    }

    @Override
    public void run(String... args) {
        if (senhaInicial == null || senhaInicial.isBlank() || usuarioRepository.count() > 0) {
            return;
        }
        String hash = passwordEncoder.encode(senhaInicial);
        usuarioRepository.saveAll(List.of(
                new Secretaria("Secretaria Acadêmica", "secretaria", hash),
                new Professor("Professor Exemplo", "professor", hash, "Engenharia de Software"),
                new Aluno("Aluno Exemplo", "aluno", hash, "2026000001")));
        log.info("Usuários iniciais criados: secretaria, professor e aluno.");
    }
}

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
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Cria usuários de exemplo (com nomes fictícios) quando o banco está vazio, para permitir o
 * primeiro login e a demonstração do sistema: a secretaria, dois professores e quatro alunos
 * (quatro alunos permitem ver uma disciplina atingir o mínimo de 3 matriculados).
 * A senha de todos vem da variável SENHA_INICIAL do arquivo .env.
 */
@Component
@Order(1)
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
                new Professor("Helena Duarte", "helena.duarte", hash, "Engenharia de Software"),
                new Professor("Marcos Vieira", "marcos.vieira", hash, "Ciência da Computação"),
                new Aluno("Lucas Martins", "lucas.martins", hash, "2026000001"),
                new Aluno("Ana Ribeiro", "ana.ribeiro", hash, "2026000002"),
                new Aluno("Pedro Alves", "pedro.alves", hash, "2026000003"),
                new Aluno("Júlia Costa", "julia.costa", hash, "2026000004")));
        log.info("Usuários iniciais criados: secretaria, 2 professores e 4 alunos.");
    }
}

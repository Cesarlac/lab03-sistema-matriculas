package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.AlunoRequest;
import br.pucminas.matriculas.exception.NaoEncontradoException;
import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AlunoService {

    private final UsuarioRepository repository;
    private final MatriculaRepository matriculaRepository;
    private final PasswordEncoder passwordEncoder;

    public AlunoService(UsuarioRepository repository, MatriculaRepository matriculaRepository,
                        PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.matriculaRepository = matriculaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Aluno> listar() {
        return repository.findAll().stream().filter(Aluno.class::isInstance).map(Aluno.class::cast).toList();
    }

    public Aluno buscarPorId(String id) {
        return repository.findById(id).filter(Aluno.class::isInstance).map(Aluno.class::cast)
                .orElseThrow(() -> new NaoEncontradoException("Aluno não encontrado"));
    }

    public Aluno salvar(String id, AlunoRequest dados) {
        Aluno aluno = id == null ? new Aluno() : buscarPorId(id);
        UsuarioValidacoes.validarLoginDisponivel(repository, dados.login(), id);
        aluno.setNome(dados.nome());
        aluno.setLogin(dados.login());
        aluno.setMatricula(dados.matricula());
        aluno.setSenha(UsuarioValidacoes.senhaParaSalvar(passwordEncoder, dados.senha(), aluno.getSenha()));
        return repository.save(aluno);
    }

    public void remover(String id) {
        Aluno aluno = buscarPorId(id);
        if (matriculaRepository.existsByAluno(aluno)) {
            throw new RegraDeNegocioException("O aluno possui matrículas e não pode ser removido");
        }
        repository.delete(aluno);
    }
}

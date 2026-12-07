package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.ProfessorRequest;
import br.pucminas.matriculas.exception.NaoEncontradoException;
import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class ProfessorService {

    private final UsuarioRepository repository;
    private final DisciplinaRepository disciplinaRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfessorService(UsuarioRepository repository, DisciplinaRepository disciplinaRepository,
                            PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.disciplinaRepository = disciplinaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Professor> listar() {
        return repository.findAll().stream().filter(Professor.class::isInstance).map(Professor.class::cast).toList();
    }

    public Professor buscarPorId(String id) {
        return repository.findById(id).filter(Professor.class::isInstance).map(Professor.class::cast)
                .orElseThrow(() -> new NaoEncontradoException("Professor não encontrado"));
    }

    public Professor salvar(String id, ProfessorRequest dados) {
        Professor professor = id == null ? new Professor() : buscarPorId(id);
        UsuarioValidacoes.validarLoginDisponivel(repository, dados.login(), id);
        professor.setNome(dados.nome());
        professor.setLogin(dados.login());
        professor.setDepartamento(dados.departamento());
        professor.setSenha(UsuarioValidacoes.senhaParaSalvar(passwordEncoder, dados.senha(), professor.getSenha()));
        return repository.save(professor);
    }

    public void remover(String id) {
        Professor professor = buscarPorId(id);
        if (disciplinaRepository.existsByProfessor(professor)) {
            throw new RegraDeNegocioException("O professor leciona disciplinas e não pode ser removido");
        }
        repository.delete(professor);
    }
}

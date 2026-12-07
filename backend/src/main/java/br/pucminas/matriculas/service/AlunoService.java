package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.repository.UsuarioRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AlunoService {

    private final UsuarioRepository repository;

    public AlunoService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Aluno> listar() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Aluno buscarPorId(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Aluno salvar(Aluno aluno) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }
}

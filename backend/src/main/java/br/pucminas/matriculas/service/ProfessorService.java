package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.repository.UsuarioRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProfessorService {

    private final UsuarioRepository repository;

    public ProfessorService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Professor> listar() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Professor buscarPorId(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Professor salvar(Professor professor) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }
}

package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.repository.CursoRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public List<Curso> listar() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Curso buscarPorId(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Curso salvar(Curso curso) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }
}

package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DisciplinaService {

    private final DisciplinaRepository repository;

    public DisciplinaService(DisciplinaRepository repository) {
        this.repository = repository;
    }

    public List<Disciplina> listar() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Disciplina buscarPorId(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Disciplina salvar(Disciplina disciplina) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(String id) {
        throw new UnsupportedOperationException("Não implementado");
    }
}

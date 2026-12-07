package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.CursoRequest;
import br.pucminas.matriculas.exception.NaoEncontradoException;
import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CursoService {

    private final CursoRepository repository;
    private final DisciplinaRepository disciplinaRepository;

    public CursoService(CursoRepository repository, DisciplinaRepository disciplinaRepository) {
        this.repository = repository;
        this.disciplinaRepository = disciplinaRepository;
    }

    public List<Curso> listar() {
        return repository.findAll();
    }

    public Curso buscarPorId(String id) {
        return repository.findById(id).orElseThrow(() -> new NaoEncontradoException("Curso não encontrado"));
    }

    public Curso salvar(String id, CursoRequest dados) {
        Curso curso = id == null ? new Curso() : buscarPorId(id);
        curso.setNome(dados.nome());
        curso.setCreditos(dados.creditos());
        return repository.save(curso);
    }

    public void remover(String id) {
        Curso curso = buscarPorId(id);
        if (disciplinaRepository.existsByCurso(curso)) {
            throw new RegraDeNegocioException("O curso possui disciplinas e não pode ser removido");
        }
        repository.delete(curso);
    }
}

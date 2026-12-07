package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.DisciplinaRequest;
import br.pucminas.matriculas.exception.NaoEncontradoException;
import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DisciplinaService {

    private final DisciplinaRepository repository;
    private final MatriculaRepository matriculaRepository;
    private final CursoService cursoService;
    private final ProfessorService professorService;

    public DisciplinaService(DisciplinaRepository repository, MatriculaRepository matriculaRepository,
                             CursoService cursoService, ProfessorService professorService) {
        this.repository = repository;
        this.matriculaRepository = matriculaRepository;
        this.cursoService = cursoService;
        this.professorService = professorService;
    }

    public List<Disciplina> listar() {
        return repository.findAll();
    }

    public Disciplina buscarPorId(String id) {
        return repository.findById(id).orElseThrow(() -> new NaoEncontradoException("Disciplina não encontrada"));
    }

    public List<Disciplina> listarPorProfessor(String professorId) {
        Professor professor = professorService.buscarPorId(professorId);
        return repository.findByProfessor(professor);
    }

    public Disciplina salvar(String id, DisciplinaRequest dados) {
        Disciplina disciplina = id == null ? new Disciplina() : buscarPorId(id);
        disciplina.setCodigo(dados.codigo());
        disciplina.setNome(dados.nome());
        disciplina.setCreditos(dados.creditos());
        disciplina.setCurso(cursoService.buscarPorId(dados.cursoId()));
        boolean semProfessor = dados.professorId() == null || dados.professorId().isBlank();
        disciplina.setProfessor(semProfessor ? null : professorService.buscarPorId(dados.professorId()));
        return repository.save(disciplina);
    }

    public void remover(String id) {
        Disciplina disciplina = buscarPorId(id);
        if (matriculaRepository.existsByDisciplina(disciplina)) {
            throw new RegraDeNegocioException("A disciplina possui matrículas e não pode ser removida");
        }
        repository.delete(disciplina);
    }
}

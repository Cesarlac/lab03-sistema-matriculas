package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.CurriculoRequest;
import br.pucminas.matriculas.exception.NaoEncontradoException;
import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.repository.CurriculoRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CurriculoService {

    private final CurriculoRepository curriculoRepository;
    private final PeriodoMatriculaRepository periodoRepository;
    private final DisciplinaService disciplinaService;

    public CurriculoService(CurriculoRepository curriculoRepository, PeriodoMatriculaRepository periodoRepository,
                            DisciplinaService disciplinaService) {
        this.curriculoRepository = curriculoRepository;
        this.periodoRepository = periodoRepository;
        this.disciplinaService = disciplinaService;
    }

    public List<Curriculo> listar() {
        return curriculoRepository.findAll();
    }

    public Curriculo buscarPorId(String id) {
        return curriculoRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Currículo não encontrado"));
    }

    /** Gera o currículo do semestre com as disciplinas oferecidas. */
    public Curriculo gerar(CurriculoRequest dados) {
        if (curriculoRepository.findBySemestre(dados.semestre()).isPresent()) {
            throw new RegraDeNegocioException("Já existe um currículo para o semestre " + dados.semestre());
        }
        Curriculo curriculo = new Curriculo(dados.semestre());
        dados.disciplinaIds().forEach(id -> curriculo.adicionarDisciplina(disciplinaService.buscarPorId(id)));
        return curriculoRepository.save(curriculo);
    }

    public Curriculo buscarPorSemestre(String semestre) {
        return curriculoRepository.findBySemestre(semestre)
                .orElseThrow(() -> new NaoEncontradoException("Currículo não encontrado"));
    }

    public void remover(String id) {
        Curriculo curriculo = buscarPorId(id);
        if (periodoRepository.existsByCurriculo(curriculo)) {
            throw new RegraDeNegocioException("O currículo já possui período de matrículas e não pode ser removido");
        }
        curriculoRepository.delete(curriculo);
    }
}

package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.repository.CurriculoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;

@Service
public class PeriodoMatriculaService {

    private final PeriodoMatriculaRepository periodoRepository;
    private final CurriculoRepository curriculoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;

    public PeriodoMatriculaService(PeriodoMatriculaRepository periodoRepository,
                                   CurriculoRepository curriculoRepository,
                                   DisciplinaRepository disciplinaRepository,
                                   MatriculaRepository matriculaRepository) {
        this.periodoRepository = periodoRepository;
        this.curriculoRepository = curriculoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
    }

    public PeriodoMatricula abrir(String curriculoId, LocalDateTime dataInicio, LocalDateTime dataFim) {
        throw new UnsupportedOperationException("Não implementado");
    }

    /** Encerra o período e define cada disciplina como ATIVA (>= 3 alunos) ou CANCELADA. */
    public PeriodoMatricula encerrar(String periodoId) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public PeriodoMatricula buscarPeriodoAberto() {
        throw new UnsupportedOperationException("Não implementado");
    }
}

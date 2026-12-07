package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.repository.CurriculoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CurriculoService {

    private final CurriculoRepository curriculoRepository;
    private final DisciplinaRepository disciplinaRepository;

    public CurriculoService(CurriculoRepository curriculoRepository, DisciplinaRepository disciplinaRepository) {
        this.curriculoRepository = curriculoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    /** Gera o currículo do semestre com as disciplinas oferecidas. */
    public Curriculo gerar(String semestre, List<String> disciplinaIds) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public Curriculo buscarPorSemestre(String semestre) {
        throw new UnsupportedOperationException("Não implementado");
    }
}

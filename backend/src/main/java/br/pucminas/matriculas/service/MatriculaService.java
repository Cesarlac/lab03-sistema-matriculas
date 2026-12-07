package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final PeriodoMatriculaRepository periodoRepository;
    private final UsuarioRepository usuarioRepository;
    private final SistemaCobrancas sistemaCobrancas;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            DisciplinaRepository disciplinaRepository,
                            PeriodoMatriculaRepository periodoRepository,
                            UsuarioRepository usuarioRepository,
                            SistemaCobrancas sistemaCobrancas) {
        this.matriculaRepository = matriculaRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.periodoRepository = periodoRepository;
        this.usuarioRepository = usuarioRepository;
        this.sistemaCobrancas = sistemaCobrancas;
    }

    /**
     * Matricula o aluno na disciplina, verificando: período aberto, limite de
     * 4 obrigatórias / 2 optativas e vagas (máx. 60). Notifica o sistema de cobranças.
     */
    public Matricula matricular(String alunoId, String disciplinaId, TipoMatricula tipo) {
        throw new UnsupportedOperationException("Não implementado");
    }

    /** Cancela a matrícula, desde que o período de matrículas esteja aberto. */
    public void cancelar(String matriculaId) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<Matricula> listarPorAluno(String alunoId) {
        throw new UnsupportedOperationException("Não implementado");
    }

    /** Usado pelo professor para ver os alunos matriculados em uma disciplina. */
    public List<Aluno> listarAlunosPorDisciplina(String disciplinaId) {
        throw new UnsupportedOperationException("Não implementado");
    }
}

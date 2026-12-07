package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.AlunoMatriculadoResponse;
import br.pucminas.matriculas.exception.NaoEncontradoException;
import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.enums.MotivoCobranca;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final PeriodoMatriculaService periodoService;
    private final AlunoService alunoService;
    private final DisciplinaService disciplinaService;
    private final SistemaCobrancas sistemaCobrancas;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            DisciplinaRepository disciplinaRepository,
                            PeriodoMatriculaService periodoService,
                            AlunoService alunoService,
                            DisciplinaService disciplinaService,
                            SistemaCobrancas sistemaCobrancas) {
        this.matriculaRepository = matriculaRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.periodoService = periodoService;
        this.alunoService = alunoService;
        this.disciplinaService = disciplinaService;
        this.sistemaCobrancas = sistemaCobrancas;
    }

    /**
     * Matricula o aluno na disciplina, verificando: período aberto, disciplina no currículo,
     * limite de 4 obrigatórias / 2 optativas e vagas (máx. 60). Notifica o sistema de cobranças.
     */
    public synchronized Matricula matricular(String alunoId, String disciplinaId, TipoMatricula tipo) {
        Aluno aluno = alunoService.buscarPorId(alunoId);
        Disciplina disciplina = disciplinaService.buscarPorId(disciplinaId);
        PeriodoMatricula periodo = periodoEmAndamento();

        if (!periodo.getCurriculo().contemDisciplina(disciplinaId)) {
            throw new RegraDeNegocioException("A disciplina não faz parte do currículo deste semestre");
        }
        if (matriculaRepository.existsByAlunoAndDisciplinaAndPeriodoAndStatus(aluno, disciplina, periodo, StatusMatricula.ATIVA)) {
            throw new RegraDeNegocioException("Você já está matriculado nesta disciplina");
        }
        long doMesmoTipo = matriculaRepository.countByAlunoAndPeriodoAndTipoAndStatus(aluno, periodo, tipo, StatusMatricula.ATIVA);
        if (!aluno.podeMatricular(tipo, doMesmoTipo)) {
            throw new RegraDeNegocioException(tipo == TipoMatricula.OBRIGATORIA
                    ? "Limite de " + Aluno.MAX_OBRIGATORIAS + " disciplinas obrigatórias atingido"
                    : "Limite de " + Aluno.MAX_OPTATIVAS + " disciplinas optativas atingido");
        }
        long matriculados = periodoService.contarMatriculados(disciplina, periodo);
        if (disciplina.getStatus() == StatusDisciplina.LOTADA || !disciplina.possuiVagas(matriculados)) {
            throw new RegraDeNegocioException("Matrículas encerradas: a disciplina atingiu " + Disciplina.MAX_ALUNOS + " alunos");
        }

        Matricula matricula = matriculaRepository.save(new Matricula(aluno, disciplina, periodo, tipo));
        if (!disciplina.possuiVagas(matriculados + 1)) {
            disciplina.setStatus(StatusDisciplina.LOTADA);
            disciplinaRepository.save(disciplina);
        }
        notificarCobranca(aluno, periodo, MotivoCobranca.MATRICULA, disciplina);
        return matricula;
    }

    /** Cancela a matrícula do aluno, desde que o período de matrículas esteja aberto. */
    public synchronized void cancelar(String alunoId, String matriculaId) {
        Matricula matricula = matriculaRepository.findById(matriculaId)
                .filter(m -> m.getAluno().getId().equals(alunoId))
                .orElseThrow(() -> new NaoEncontradoException("Matrícula não encontrada"));
        if (matricula.getStatus() == StatusMatricula.CANCELADA) {
            throw new RegraDeNegocioException("Esta matrícula já foi cancelada");
        }
        PeriodoMatricula periodo = matricula.getPeriodo();
        if (!periodoService.estaAbertoAgora(periodo)) {
            throw new RegraDeNegocioException("O período de matrículas não está aberto");
        }
        matricula.cancelar();
        matriculaRepository.save(matricula);

        Disciplina disciplina = matricula.getDisciplina();
        if (disciplina.getStatus() == StatusDisciplina.LOTADA) {
            disciplina.setStatus(StatusDisciplina.ABERTA);
            disciplinaRepository.save(disciplina);
        }
        notificarCobranca(matricula.getAluno(), periodo, MotivoCobranca.CANCELAMENTO, disciplina);
    }

    public List<Matricula> listarPorAluno(String alunoId) {
        Aluno aluno = alunoService.buscarPorId(alunoId);
        return matriculaRepository.findByAluno(aluno).stream()
                .sorted(Comparator.comparing(Matricula::getDataMatricula).reversed())
                .toList();
    }

    /** Usado pelo professor para ver os alunos matriculados em uma das suas disciplinas. */
    public List<AlunoMatriculadoResponse> listarAlunosPorDisciplina(String professorId, String disciplinaId) {
        Disciplina disciplina = disciplinaService.buscarPorId(disciplinaId);
        if (disciplina.getProfessor() == null || !disciplina.getProfessor().getId().equals(professorId)) {
            throw new NaoEncontradoException("Disciplina não encontrada entre as suas disciplinas");
        }
        return matriculaRepository.findByDisciplinaAndStatus(disciplina, StatusMatricula.ATIVA).stream()
                .map(m -> new AlunoMatriculadoResponse(m.getId(), m.getAluno().getId(), m.getAluno().getNome(),
                        m.getAluno().getMatricula(), m.getTipo(), m.getSemestre()))
                .sorted(Comparator.comparing(AlunoMatriculadoResponse::semestre).reversed()
                        .thenComparing(AlunoMatriculadoResponse::nome))
                .toList();
    }

    private PeriodoMatricula periodoEmAndamento() {
        PeriodoMatricula periodo = periodoService.buscarPeriodoAberto();
        if (!periodoService.estaAbertoAgora(periodo)) {
            throw new RegraDeNegocioException("Fora do período de matrículas");
        }
        return periodo;
    }

    /** Envia ao sistema de cobranças as disciplinas que o aluno deve pagar no semestre após a mudança. */
    private void notificarCobranca(Aluno aluno, PeriodoMatricula periodo, MotivoCobranca motivo, Disciplina disciplina) {
        List<Matricula> ativas = matriculaRepository.findByAlunoAndPeriodoAndStatus(aluno, periodo, StatusMatricula.ATIVA);
        sistemaCobrancas.notificar(aluno, periodo.getCurriculo().getSemestre(), motivo, disciplina, ativas);
    }
}

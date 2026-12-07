package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.DisciplinaOfertadaResponse;
import br.pucminas.matriculas.dto.PeriodoRequest;
import br.pucminas.matriculas.exception.NaoEncontradoException;
import br.pucminas.matriculas.exception.RegraDeNegocioException;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.enums.MotivoCobranca;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PeriodoMatriculaService {

    private final PeriodoMatriculaRepository periodoRepository;
    private final CurriculoService curriculoService;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final SistemaCobrancas sistemaCobrancas;

    public PeriodoMatriculaService(PeriodoMatriculaRepository periodoRepository,
                                   CurriculoService curriculoService,
                                   DisciplinaRepository disciplinaRepository,
                                   MatriculaRepository matriculaRepository,
                                   SistemaCobrancas sistemaCobrancas) {
        this.periodoRepository = periodoRepository;
        this.curriculoService = curriculoService;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.sistemaCobrancas = sistemaCobrancas;
    }

    public List<PeriodoMatricula> listar() {
        return periodoRepository.findAll();
    }

    public PeriodoMatricula buscarPorId(String id) {
        return periodoRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Período de matrículas não encontrado"));
    }

    /** Abre um período de matrículas para o currículo. Só pode haver um período não encerrado por vez. */
    public PeriodoMatricula abrir(PeriodoRequest dados) {
        if (!dados.dataFim().isAfter(dados.dataInicio())) {
            throw new RegraDeNegocioException("A data de fim deve ser posterior à data de início");
        }
        if (!periodoRepository.findByEncerradoFalse().isEmpty()) {
            throw new RegraDeNegocioException("Já existe um período de matrículas em andamento. Encerre-o antes de abrir outro");
        }
        Curriculo curriculo = curriculoService.buscarPorId(dados.curriculoId());
        if (periodoRepository.existsByCurriculo(curriculo)) {
            throw new RegraDeNegocioException("Este currículo já teve um período de matrículas");
        }
        for (Disciplina disciplina : curriculo.getDisciplinas()) {
            disciplina.setStatus(StatusDisciplina.ABERTA);
            disciplinaRepository.save(disciplina);
        }
        return periodoRepository.save(new PeriodoMatricula(curriculo, dados.dataInicio(), dados.dataFim()));
    }

    /**
     * Encerra o período e define cada disciplina como ATIVA (>= 3 alunos) ou CANCELADA.
     * Os alunos das disciplinas canceladas têm a cobrança refeita (estorno) no sistema de cobranças.
     */
    public List<DisciplinaOfertadaResponse> encerrar(String periodoId) {
        PeriodoMatricula periodo = buscarPorId(periodoId);
        if (periodo.isEncerrado()) {
            throw new RegraDeNegocioException("Este período já foi encerrado");
        }
        List<Matricula> emDisciplinasCanceladas = new ArrayList<>();
        List<DisciplinaOfertadaResponse> resultado = periodo.getCurriculo().getDisciplinas().stream().map(disciplina -> {
            List<Matricula> matriculas = matriculaRepository.findByDisciplinaAndPeriodoAndStatus(disciplina, periodo, StatusMatricula.ATIVA);
            long matriculados = matriculas.size();
            disciplina.definirSituacaoFinal(matriculados);
            disciplinaRepository.save(disciplina);
            matriculas.forEach(m -> m.registrarSituacaoFinal(disciplina.getStatus()));
            matriculaRepository.saveAll(matriculas);
            if (disciplina.getStatus() == StatusDisciplina.CANCELADA) {
                emDisciplinasCanceladas.addAll(matriculas);
            }
            return DisciplinaOfertadaResponse.de(disciplina, matriculados);
        }).toList();
        periodo.encerrar();
        periodoRepository.save(periodo);
        emDisciplinasCanceladas.forEach(m -> notificarEstorno(m, periodo));
        return resultado;
    }

    /** O aluno deixa de pagar a disciplina cancelada: passa a ser cobrado só pelas que ficaram ativas. */
    private void notificarEstorno(Matricula cancelada, PeriodoMatricula periodo) {
        List<Matricula> cobradas = matriculaRepository
                .findByAlunoAndPeriodoAndStatus(cancelada.getAluno(), periodo, StatusMatricula.ATIVA).stream()
                .filter(m -> m.getSituacaoFinal() == StatusDisciplina.ATIVA)
                .toList();
        sistemaCobrancas.notificar(cancelada.getAluno(), periodo.getCurriculo().getSemestre(),
                MotivoCobranca.DISCIPLINA_CANCELADA, cancelada.getDisciplina(), cobradas);
    }

    /** Período não encerrado atual (pode ainda não ter começado ou já ter passado da data de fim). */
    public PeriodoMatricula buscarPeriodoAberto() {
        return periodoRepository.findByEncerradoFalse().stream().findFirst()
                .orElseThrow(() -> new NaoEncontradoException("Não há período de matrículas aberto"));
    }

    /** Disciplinas do currículo do período, com matriculados e vagas. */
    public List<DisciplinaOfertadaResponse> listarDisciplinasOfertadas(PeriodoMatricula periodo) {
        return periodo.getCurriculo().getDisciplinas().stream()
                .map(d -> DisciplinaOfertadaResponse.de(d, contarMatriculados(d, periodo)))
                .toList();
    }

    long contarMatriculados(Disciplina disciplina, PeriodoMatricula periodo) {
        return matriculaRepository.countByDisciplinaAndPeriodoAndStatus(disciplina, periodo, StatusMatricula.ATIVA);
    }

    public boolean estaAbertoAgora(PeriodoMatricula periodo) {
        return periodo.estaAberto(LocalDateTime.now());
    }
}

package br.pucminas.matriculas.config;

import br.pucminas.matriculas.dto.CurriculoRequest;
import br.pucminas.matriculas.dto.CursoRequest;
import br.pucminas.matriculas.dto.DisciplinaRequest;
import br.pucminas.matriculas.dto.PeriodoRequest;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.CurriculoRepository;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import br.pucminas.matriculas.service.CurriculoService;
import br.pucminas.matriculas.service.CursoService;
import br.pucminas.matriculas.service.DisciplinaService;
import br.pucminas.matriculas.service.MatriculaService;
import br.pucminas.matriculas.service.PeriodoMatriculaService;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Prepara um cenário de demonstração quando ainda não há cursos nem currículos: dois cursos,
 * oito disciplinas, o currículo 2027/1 com período de matrículas aberto e algumas matrículas
 * de alunos. As matrículas passam pelo MatriculaService, então as regras de negócio são
 * verificadas e o sistema de cobranças é notificado como em uma matrícula feita pela tela.
 * Pode ser desligado com app.seed.dados-exemplo=false.
 */
@Component
@Order(2)
public class CargaDeDadosDeExemplo implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(CargaDeDadosDeExemplo.class);
    private static final String SEMESTRE = "2027/1";

    private final boolean ativa;
    private final String senhaInicial;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;
    private final CurriculoRepository curriculoRepository;
    private final CursoService cursoService;
    private final DisciplinaService disciplinaService;
    private final CurriculoService curriculoService;
    private final PeriodoMatriculaService periodoService;
    private final MatriculaService matriculaService;

    public CargaDeDadosDeExemplo(@Value("${app.seed.dados-exemplo:true}") boolean ativa,
                                 @Value("${app.seed.senha-inicial}") String senhaInicial,
                                 UsuarioRepository usuarioRepository,
                                 CursoRepository cursoRepository,
                                 CurriculoRepository curriculoRepository,
                                 CursoService cursoService,
                                 DisciplinaService disciplinaService,
                                 CurriculoService curriculoService,
                                 PeriodoMatriculaService periodoService,
                                 MatriculaService matriculaService) {
        this.ativa = ativa;
        this.senhaInicial = senhaInicial;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
        this.curriculoRepository = curriculoRepository;
        this.cursoService = cursoService;
        this.disciplinaService = disciplinaService;
        this.curriculoService = curriculoService;
        this.periodoService = periodoService;
        this.matriculaService = matriculaService;
    }

    @Override
    public void run(String... args) {
        if (!ativa || senhaInicial == null || senhaInicial.isBlank()
                || cursoRepository.count() > 0 || curriculoRepository.count() > 0) {
            return;
        }
        String helena = idDoUsuario("helena.duarte");
        String marcos = idDoUsuario("marcos.vieira");
        if (helena == null || marcos == null) {
            return;
        }

        Curso es = cursoService.salvar(null, new CursoRequest("Engenharia de Software", 240));
        Curso cc = cursoService.salvar(null, new CursoRequest("Ciência da Computação", 240));

        Map<String, Disciplina> disciplinas = new LinkedHashMap<>();
        List.of(
                new DisciplinaRequest("ES101", "Algoritmos e Estruturas de Dados", 4, es.getId(), helena),
                new DisciplinaRequest("ES102", "Engenharia de Requisitos", 4, es.getId(), marcos),
                new DisciplinaRequest("ES103", "Banco de Dados", 4, es.getId(), helena),
                new DisciplinaRequest("ES104", "Programação Modular", 4, es.getId(), marcos),
                new DisciplinaRequest("ES105", "Interação Humano-Computador", 2, es.getId(), helena),
                new DisciplinaRequest("ES106", "Computação em Nuvem", 2, es.getId(), marcos),
                new DisciplinaRequest("ES107", "Gestão de Projetos", 4, es.getId(), helena),
                new DisciplinaRequest("CC101", "Inteligência Artificial", 4, cc.getId(), marcos))
                .forEach(dados -> disciplinas.put(dados.codigo(), disciplinaService.salvar(null, dados)));

        Curriculo curriculo = curriculoService.gerar(new CurriculoRequest(SEMESTRE,
                disciplinas.values().stream().map(Disciplina::getId).toList()));
        LocalDateTime agora = LocalDateTime.now();
        periodoService.abrir(new PeriodoRequest(curriculo.getId(), agora.minusDays(2), agora.plusDays(14)));

        matricular("ana.ribeiro", disciplinas, List.of("ES101", "ES102", "ES103", "ES104"), List.of("ES105", "ES106"));
        matricular("pedro.alves", disciplinas, List.of("ES101", "ES103", "ES107"), List.of("CC101"));
        matricular("julia.costa", disciplinas, List.of("ES101", "ES102"), List.of("ES105"));

        log.info("Dados de exemplo criados: 2 cursos, {} disciplinas, currículo {} com período aberto e matrículas de 3 alunos.",
                disciplinas.size(), SEMESTRE);
    }

    private String idDoUsuario(String login) {
        return usuarioRepository.findByLogin(login).map(Usuario::getId).orElse(null);
    }

    private void matricular(String login, Map<String, Disciplina> disciplinas,
                            List<String> obrigatorias, List<String> optativas) {
        String alunoId = idDoUsuario(login);
        if (alunoId == null) {
            return;
        }
        obrigatorias.forEach(codigo -> matriculaService.matricular(alunoId, disciplinas.get(codigo).getId(), TipoMatricula.OBRIGATORIA));
        optativas.forEach(codigo -> matriculaService.matricular(alunoId, disciplinas.get(codigo).getId(), TipoMatricula.OPTATIVA));
    }
}

package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.MotivoCobranca;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Notificação enviada ao sistema de cobranças. Guarda uma cópia dos dados do aluno e das
 * disciplinas cobradas no momento do envio, como um registro histórico (não muda depois).
 */
@Document(collection = "notificacoes_cobranca")
public class NotificacaoCobranca {

    @Id
    private String id;
    private String alunoId;
    private String alunoNome;
    private String alunoMatricula;
    private String semestre;
    private MotivoCobranca motivo;
    /** Disciplina que gerou a notificação (matriculada, cancelada pelo aluno ou cancelada no encerramento). */
    private String disciplinaCodigo;
    private String disciplinaNome;
    /** Disciplinas que o aluno passa a pagar no semestre depois desta mudança. */
    private List<String> disciplinasCobradas;
    private int creditosCobrados;
    private LocalDateTime dataHora;

    public NotificacaoCobranca() {
    }

    public NotificacaoCobranca(Aluno aluno, String semestre, MotivoCobranca motivo, Disciplina disciplina,
                               List<Matricula> matriculasCobradas) {
        this.alunoId = aluno.getId();
        this.alunoNome = aluno.getNome();
        this.alunoMatricula = aluno.getMatricula();
        this.semestre = semestre;
        this.motivo = motivo;
        this.disciplinaCodigo = disciplina.getCodigo();
        this.disciplinaNome = disciplina.getNome();
        this.disciplinasCobradas = matriculasCobradas.stream().map(m -> m.getDisciplina().getCodigo()).sorted().toList();
        this.creditosCobrados = matriculasCobradas.stream().mapToInt(m -> m.getDisciplina().getCreditos()).sum();
        this.dataHora = LocalDateTime.now();
    }

    public String getId() { return id; }
    public String getAlunoId() { return alunoId; }
    public String getAlunoNome() { return alunoNome; }
    public String getAlunoMatricula() { return alunoMatricula; }
    public String getSemestre() { return semestre; }
    public MotivoCobranca getMotivo() { return motivo; }
    public String getDisciplinaCodigo() { return disciplinaCodigo; }
    public String getDisciplinaNome() { return disciplinaNome; }
    public List<String> getDisciplinasCobradas() { return disciplinasCobradas; }
    public int getCreditosCobrados() { return creditosCobrados; }
    public LocalDateTime getDataHora() { return dataHora; }
}

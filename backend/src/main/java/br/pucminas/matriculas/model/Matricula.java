package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

/** Matrícula de um aluno em uma disciplina, dentro de um período de matrículas. */
@Document(collection = "matriculas")
public class Matricula {

    @Id
    private String id;
    @DocumentReference(lazy = true)
    private Aluno aluno;
    @DocumentReference(lazy = true)
    private Disciplina disciplina;
    @DocumentReference(lazy = true)
    private PeriodoMatricula periodo;
    private TipoMatricula tipo;
    private StatusMatricula status = StatusMatricula.ATIVA;
    private LocalDateTime dataMatricula;

    public Matricula() {
    }

    public Matricula(Aluno aluno, Disciplina disciplina, PeriodoMatricula periodo, TipoMatricula tipo) {
        this.aluno = aluno;
        this.disciplina = disciplina;
        this.periodo = periodo;
        this.tipo = tipo;
        this.dataMatricula = LocalDateTime.now();
    }

    public void cancelar() {
        throw new UnsupportedOperationException("Não implementado");
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Aluno getAluno() { return aluno; }
    public void setAluno(Aluno aluno) { this.aluno = aluno; }
    public Disciplina getDisciplina() { return disciplina; }
    public void setDisciplina(Disciplina disciplina) { this.disciplina = disciplina; }
    public PeriodoMatricula getPeriodo() { return periodo; }
    public void setPeriodo(PeriodoMatricula periodo) { this.periodo = periodo; }
    public TipoMatricula getTipo() { return tipo; }
    public void setTipo(TipoMatricula tipo) { this.tipo = tipo; }
    public StatusMatricula getStatus() { return status; }
    public void setStatus(StatusMatricula status) { this.status = status; }
    public LocalDateTime getDataMatricula() { return dataMatricula; }
    public void setDataMatricula(LocalDateTime dataMatricula) { this.dataMatricula = dataMatricula; }
}

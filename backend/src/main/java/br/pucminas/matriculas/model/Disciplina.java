package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.StatusDisciplina;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

@Document(collection = "disciplinas")
public class Disciplina {

    public static final int MIN_ALUNOS = 3;
    public static final int MAX_ALUNOS = 60;

    @Id
    private String id;
    private String codigo;
    private String nome;
    private int creditos;
    @DocumentReference(lazy = true)
    private Curso curso;
    @DocumentReference(lazy = true)
    private Professor professor;
    private StatusDisciplina status = StatusDisciplina.ABERTA;

    public Disciplina() {
    }

    public Disciplina(String codigo, String nome, int creditos, Curso curso) {
        this.codigo = codigo;
        this.nome = nome;
        this.creditos = creditos;
        this.curso = curso;
    }

    /** Indica se ainda há vagas (menos de 60 alunos matriculados). */
    public boolean possuiVagas(long quantidadeMatriculados) {
        throw new UnsupportedOperationException("Não implementado");
    }

    /** Ao final do período: ATIVA se tiver pelo menos 3 alunos, senão CANCELADA. */
    public void definirSituacaoFinal(long quantidadeMatriculados) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }
    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }
    public StatusDisciplina getStatus() { return status; }
    public void setStatus(StatusDisciplina status) { this.status = status; }
}

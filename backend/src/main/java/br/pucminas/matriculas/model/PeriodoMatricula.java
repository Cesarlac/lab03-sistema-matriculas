package br.pucminas.matriculas.model;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

/** Período em que os alunos podem se matricular e cancelar matrículas. */
@Document(collection = "periodos_matricula")
public class PeriodoMatricula {

    @Id
    private String id;
    @DocumentReference(lazy = true)
    private Curriculo curriculo;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private boolean encerrado;

    public PeriodoMatricula() {
    }

    public PeriodoMatricula(Curriculo curriculo, LocalDateTime dataInicio, LocalDateTime dataFim) {
        this.curriculo = curriculo;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    /** Indica se o período está aberto no momento informado. */
    public boolean estaAberto(LocalDateTime momento) {
        return !encerrado && !momento.isBefore(dataInicio) && !momento.isAfter(dataFim);
    }

    public void encerrar() {
        this.encerrado = true;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public Curriculo getCurriculo() { return curriculo; }
    public void setCurriculo(Curriculo curriculo) { this.curriculo = curriculo; }
    public LocalDateTime getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDateTime dataInicio) { this.dataInicio = dataInicio; }
    public LocalDateTime getDataFim() { return dataFim; }
    public void setDataFim(LocalDateTime dataFim) { this.dataFim = dataFim; }
    public boolean isEncerrado() { return encerrado; }
    public void setEncerrado(boolean encerrado) { this.encerrado = encerrado; }
}

package br.pucminas.matriculas.model;

import java.util.ArrayList;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;

/** Currículo gerado pela secretaria com as disciplinas oferecidas em um semestre. */
@Document(collection = "curriculos")
public class Curriculo {

    @Id
    private String id;
    /** Ex.: "2027/1". */
    private String semestre;
    @DocumentReference(lazy = true)
    private List<Disciplina> disciplinas = new ArrayList<>();

    public Curriculo() {
    }

    public Curriculo(String semestre) {
        this.semestre = semestre;
    }

    public void adicionarDisciplina(Disciplina disciplina) {
        boolean jaExiste = disciplinas.stream().anyMatch(d -> d.getId().equals(disciplina.getId()));
        if (!jaExiste) {
            disciplinas.add(disciplina);
        }
    }

    public void removerDisciplina(Disciplina disciplina) {
        disciplinas.removeIf(d -> d.getId().equals(disciplina.getId()));
    }

    public boolean contemDisciplina(String disciplinaId) {
        return disciplinas.stream().anyMatch(d -> d.getId().equals(disciplinaId));
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }
    public List<Disciplina> getDisciplinas() { return disciplinas; }
    public void setDisciplinas(List<Disciplina> disciplinas) { this.disciplinas = disciplinas; }
}

package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.Perfil;
import org.springframework.data.annotation.TypeAlias;

@TypeAlias("professor")
public class Professor extends Usuario {

    private String departamento;

    public Professor() {
    }

    public Professor(String nome, String login, String senha, String departamento) {
        super(nome, login, senha);
        this.departamento = departamento;
    }

    @Override
    public Perfil getPerfil() { return Perfil.PROFESSOR; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}

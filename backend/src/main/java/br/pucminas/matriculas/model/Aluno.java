package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.Perfil;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import org.springframework.data.annotation.TypeAlias;

@TypeAlias("aluno")
public class Aluno extends Usuario {

    public static final int MAX_OBRIGATORIAS = 4;
    public static final int MAX_OPTATIVAS = 2;

    private String matricula;

    public Aluno() {
    }

    public Aluno(String nome, String login, String senha, String matricula) {
        super(nome, login, senha);
        this.matricula = matricula;
    }

    /**
     * Verifica se o aluno ainda pode se matricular em uma disciplina do tipo informado,
     * respeitando o limite de 4 obrigatórias e 2 optativas.
     */
    public boolean podeMatricular(TipoMatricula tipo, long quantidadeAtualDoTipo) {
        long limite = tipo == TipoMatricula.OBRIGATORIA ? MAX_OBRIGATORIAS : MAX_OPTATIVAS;
        return quantidadeAtualDoTipo < limite;
    }

    @Override
    public Perfil getPerfil() { return Perfil.ALUNO; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }
}

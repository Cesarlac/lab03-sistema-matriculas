package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.Perfil;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Classe base de todos os usuários do sistema. Todos acessam com login e senha. */
@Document(collection = "usuarios")
public abstract class Usuario {

    @Id
    private String id;
    private String nome;
    @Indexed(unique = true)
    private String login;
    private String senha;

    protected Usuario() {
    }

    protected Usuario(String nome, String login, String senha) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    /** Valida a senha informada no login comparando com o hash (BCrypt) armazenado. */
    public boolean autenticar(String senhaInformada, PasswordEncoder encoder) {
        return senhaInformada != null && senha != null && encoder.matches(senhaInformada, senha);
    }

    public abstract Perfil getPerfil();

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }
    @JsonIgnore
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
}

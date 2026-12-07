package br.pucminas.matriculas.repository;

import java.util.Optional;
import br.pucminas.matriculas.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByLogin(String login);
}

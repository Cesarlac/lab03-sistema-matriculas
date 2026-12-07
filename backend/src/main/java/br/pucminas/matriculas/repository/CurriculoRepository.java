package br.pucminas.matriculas.repository;

import java.util.Optional;
import br.pucminas.matriculas.model.Curriculo;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CurriculoRepository extends MongoRepository<Curriculo, String> {

    Optional<Curriculo> findBySemestre(String semestre);
}

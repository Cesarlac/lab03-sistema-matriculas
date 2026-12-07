package br.pucminas.matriculas.repository;

import java.util.List;
import br.pucminas.matriculas.model.PeriodoMatricula;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PeriodoMatriculaRepository extends MongoRepository<PeriodoMatricula, String> {

    List<PeriodoMatricula> findByEncerradoFalse();
}

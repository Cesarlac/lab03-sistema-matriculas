package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.PeriodoMatricula;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PeriodoMatriculaRepository extends MongoRepository<PeriodoMatricula, String> {

    List<PeriodoMatricula> findByEncerradoFalse();

    boolean existsByCurriculo(Curriculo curriculo);
}

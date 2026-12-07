package br.pucminas.matriculas.repository;

import java.util.List;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.Disciplina;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DisciplinaRepository extends MongoRepository<Disciplina, String> {

    List<Disciplina> findByProfessor(Professor professor);
}

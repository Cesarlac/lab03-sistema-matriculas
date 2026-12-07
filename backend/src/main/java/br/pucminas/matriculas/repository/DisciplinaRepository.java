package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Professor;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DisciplinaRepository extends MongoRepository<Disciplina, String> {

    List<Disciplina> findByProfessor(Professor professor);

    boolean existsByCurso(Curso curso);

    boolean existsByProfessor(Professor professor);
}

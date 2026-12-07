package br.pucminas.matriculas.repository;

import java.util.List;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.model.Matricula;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {

    List<Matricula> findByAluno(Aluno aluno);

    List<Matricula> findByDisciplinaAndStatus(Disciplina disciplina, StatusMatricula status);

    long countByDisciplinaAndStatus(Disciplina disciplina, StatusMatricula status);

    long countByAlunoAndPeriodoAndTipoAndStatus(Aluno aluno, PeriodoMatricula periodo, TipoMatricula tipo, StatusMatricula status);
}

package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {

    List<Matricula> findByAluno(Aluno aluno);

    List<Matricula> findByAlunoAndPeriodoAndStatus(Aluno aluno, PeriodoMatricula periodo, StatusMatricula status);

    List<Matricula> findByDisciplinaAndStatus(Disciplina disciplina, StatusMatricula status);

    List<Matricula> findByDisciplinaAndPeriodoAndStatus(Disciplina disciplina, PeriodoMatricula periodo, StatusMatricula status);

    long countByDisciplinaAndPeriodoAndStatus(Disciplina disciplina, PeriodoMatricula periodo, StatusMatricula status);

    long countByAlunoAndPeriodoAndTipoAndStatus(Aluno aluno, PeriodoMatricula periodo, TipoMatricula tipo, StatusMatricula status);

    boolean existsByAlunoAndDisciplinaAndPeriodoAndStatus(Aluno aluno, Disciplina disciplina, PeriodoMatricula periodo, StatusMatricula status);

    boolean existsByDisciplina(Disciplina disciplina);

    boolean existsByAluno(Aluno aluno);
}

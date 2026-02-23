package br.edu.sga.repository;

import br.edu.sga.model.Matricula;

import java.sql.Connection;
import java.util.Optional;

public interface MatriculaRepository {
    Matricula save(Connection connection, Matricula matricula);

    void cancel(Connection connection, Long alunoId, Long disciplinaId);

    boolean existsActiveEnrollment(Connection connection, Long alunoId, Long disciplinaId);

    int countActiveByDisciplina(Connection connection, Long disciplinaId);

    Optional<Matricula> findActive(Connection connection, Long alunoId, Long disciplinaId);
}

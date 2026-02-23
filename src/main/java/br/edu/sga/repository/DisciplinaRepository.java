package br.edu.sga.repository;

import br.edu.sga.model.Disciplina;

import java.util.Optional;

public interface DisciplinaRepository {
    Disciplina save(Disciplina disciplina);

    Disciplina update(Disciplina disciplina);

    Optional<Disciplina> findById(Long id);
}

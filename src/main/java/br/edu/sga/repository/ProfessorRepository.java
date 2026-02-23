package br.edu.sga.repository;

import br.edu.sga.model.Professor;

import java.util.Optional;

public interface ProfessorRepository {
    Professor save(Professor professor);

    Professor update(Professor professor);

    Optional<Professor> findById(Long id);
}

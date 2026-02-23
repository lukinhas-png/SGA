package br.edu.sga.repository;

import br.edu.sga.model.Aluno;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository {
    Aluno save(Aluno aluno);

    Aluno update(Aluno aluno);

    void deleteById(Long id);

    Optional<Aluno> findById(Long id);

    Optional<Aluno> findByRa(String ra);

    List<Aluno> findAll();
}

package br.edu.sga.service;

import br.edu.sga.exception.NotFoundException;
import br.edu.sga.model.Professor;
import br.edu.sga.repository.ProfessorRepository;

public class ProfessorService {
    private final ProfessorRepository professorRepository;

    public ProfessorService(ProfessorRepository professorRepository) {
        this.professorRepository = professorRepository;
    }

    public Professor cadastrar(Professor professor) {
        return professorRepository.save(professor);
    }

    public Professor atualizar(Professor professor) {
        professorRepository.findById(professor.getId())
                .orElseThrow(() -> new NotFoundException("Professor não encontrado para id: " + professor.getId()));
        return professorRepository.update(professor);
    }
}

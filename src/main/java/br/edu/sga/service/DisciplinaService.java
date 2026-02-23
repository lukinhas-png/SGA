package br.edu.sga.service;

import br.edu.sga.exception.NotFoundException;
import br.edu.sga.model.Disciplina;
import br.edu.sga.repository.DisciplinaRepository;
import br.edu.sga.repository.ProfessorRepository;

public class DisciplinaService {
    private final DisciplinaRepository disciplinaRepository;
    private final ProfessorRepository professorRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository, ProfessorRepository professorRepository) {
        this.disciplinaRepository = disciplinaRepository;
        this.professorRepository = professorRepository;
    }

    public Disciplina cadastrar(Disciplina disciplina) {
        validarProfessor(disciplina.getProfessorId());
        return disciplinaRepository.save(disciplina);
    }

    public Disciplina atualizar(Disciplina disciplina) {
        disciplinaRepository.findById(disciplina.getId())
                .orElseThrow(() -> new NotFoundException("Disciplina não encontrada para id: " + disciplina.getId()));
        validarProfessor(disciplina.getProfessorId());
        return disciplinaRepository.update(disciplina);
    }

    public Disciplina buscarPorId(Long id) {
        return disciplinaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Disciplina não encontrada para id: " + id));
    }

    private void validarProfessor(Long professorId) {
        professorRepository.findById(professorId)
                .orElseThrow(() -> new NotFoundException("Professor não encontrado para id: " + professorId));
    }
}

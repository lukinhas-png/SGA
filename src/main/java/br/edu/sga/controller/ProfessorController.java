package br.edu.sga.controller;

import br.edu.sga.model.Professor;
import br.edu.sga.service.ProfessorService;

public class ProfessorController {
    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    public Professor cadastrar(Professor professor) {
        return professorService.cadastrar(professor);
    }

    public Professor atualizar(Professor professor) {
        return professorService.atualizar(professor);
    }
}

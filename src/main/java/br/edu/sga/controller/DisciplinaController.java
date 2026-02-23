package br.edu.sga.controller;

import br.edu.sga.model.Disciplina;
import br.edu.sga.service.DisciplinaService;

public class DisciplinaController {
    private final DisciplinaService disciplinaService;

    public DisciplinaController(DisciplinaService disciplinaService) {
        this.disciplinaService = disciplinaService;
    }

    public Disciplina cadastrar(Disciplina disciplina) {
        return disciplinaService.cadastrar(disciplina);
    }

    public Disciplina atualizar(Disciplina disciplina) {
        return disciplinaService.atualizar(disciplina);
    }
}

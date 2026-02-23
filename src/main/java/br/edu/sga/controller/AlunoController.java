package br.edu.sga.controller;

import br.edu.sga.model.Aluno;
import br.edu.sga.service.AlunoService;

import java.util.List;

public class AlunoController {
    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    public Aluno cadastrar(Aluno aluno) {
        return alunoService.cadastrar(aluno);
    }

    public Aluno atualizar(Aluno aluno) {
        return alunoService.atualizar(aluno);
    }

    public void excluir(Long id) {
        alunoService.excluir(id);
    }

    public Aluno consultarPorRa(String ra) {
        return alunoService.consultarPorRa(ra);
    }

    public List<Aluno> listar() {
        return alunoService.listar();
    }
}

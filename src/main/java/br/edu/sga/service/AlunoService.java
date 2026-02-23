package br.edu.sga.service;

import br.edu.sga.exception.NotFoundException;
import br.edu.sga.model.Aluno;
import br.edu.sga.repository.AlunoRepository;

import java.util.List;

public class AlunoService {
    private final AlunoRepository alunoRepository;

    public AlunoService(AlunoRepository alunoRepository) {
        this.alunoRepository = alunoRepository;
    }

    public Aluno cadastrar(Aluno aluno) {
        return alunoRepository.save(aluno);
    }

    public Aluno atualizar(Aluno aluno) {
        validarExistencia(aluno.getId());
        return alunoRepository.update(aluno);
    }

    public void excluir(Long id) {
        validarExistencia(id);
        alunoRepository.deleteById(id);
    }

    public Aluno consultarPorRa(String ra) {
        return alunoRepository.findByRa(ra)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado para RA: " + ra));
    }

    public List<Aluno> listar() {
        return alunoRepository.findAll();
    }

    private void validarExistencia(Long id) {
        alunoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado para id: " + id));
    }
}

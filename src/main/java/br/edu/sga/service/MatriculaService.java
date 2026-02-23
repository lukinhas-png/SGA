package br.edu.sga.service;

import br.edu.sga.config.TransactionManager;
import br.edu.sga.dto.MatriculaRequestDTO;
import br.edu.sga.exception.BusinessRuleException;
import br.edu.sga.exception.NotFoundException;
import br.edu.sga.model.Matricula;
import br.edu.sga.model.StatusMatricula;
import br.edu.sga.repository.AlunoRepository;
import br.edu.sga.repository.DisciplinaRepository;
import br.edu.sga.repository.MatriculaRepository;

import java.time.LocalDateTime;

public class MatriculaService {
    private final AlunoRepository alunoRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final TransactionManager transactionManager;

    public MatriculaService(AlunoRepository alunoRepository,
                            DisciplinaRepository disciplinaRepository,
                            MatriculaRepository matriculaRepository,
                            TransactionManager transactionManager) {
        this.alunoRepository = alunoRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.transactionManager = transactionManager;
    }

    public Matricula realizarMatricula(MatriculaRequestDTO request) {
        validarEntidades(request.alunoId(), request.disciplinaId());
        return transactionManager.executeInTransaction(conn -> {
            if (matriculaRepository.existsActiveEnrollment(conn, request.alunoId(), request.disciplinaId())) {
                throw new BusinessRuleException("Aluno já possui matrícula ativa para esta disciplina");
            }
            int totalAtivas = matriculaRepository.countActiveByDisciplina(conn, request.disciplinaId());
            int limite = disciplinaRepository.findById(request.disciplinaId()).orElseThrow().getLimiteVagas();
            if (totalAtivas >= limite) {
                throw new BusinessRuleException("Limite de vagas atingido para a disciplina");
            }
            Matricula matricula = new Matricula(null, request.alunoId(), request.disciplinaId(), LocalDateTime.now(), StatusMatricula.ATIVA);
            return matriculaRepository.save(conn, matricula);
        });
    }

    public void cancelarMatricula(MatriculaRequestDTO request) {
        transactionManager.executeInTransaction(conn -> {
            matriculaRepository.findActive(conn, request.alunoId(), request.disciplinaId())
                    .orElseThrow(() -> new NotFoundException("Matrícula ativa não encontrada"));
            matriculaRepository.cancel(conn, request.alunoId(), request.disciplinaId());
            return null;
        });
    }

    private void validarEntidades(Long alunoId, Long disciplinaId) {
        alunoRepository.findById(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado para id: " + alunoId));
        disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new NotFoundException("Disciplina não encontrada para id: " + disciplinaId));
    }
}

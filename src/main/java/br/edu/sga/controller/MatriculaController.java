package br.edu.sga.controller;

import br.edu.sga.dto.MatriculaRequestDTO;
import br.edu.sga.model.Matricula;
import br.edu.sga.service.MatriculaService;

public class MatriculaController {
    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    public Matricula matricular(MatriculaRequestDTO requestDTO) {
        return matriculaService.realizarMatricula(requestDTO);
    }

    public void cancelar(MatriculaRequestDTO requestDTO) {
        matriculaService.cancelarMatricula(requestDTO);
    }
}

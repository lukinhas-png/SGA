package br.edu.sga.model;

public class Professor extends Pessoa {
    private String registro;

    public Professor() {
    }

    public Professor(Long id, String nome, String email, String registro) {
        super(id, nome, email);
        this.registro = registro;
    }

    public String getRegistro() {
        return registro;
    }

    public void setRegistro(String registro) {
        this.registro = registro;
    }
}

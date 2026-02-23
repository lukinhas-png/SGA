package br.edu.sga.model;

public class Aluno extends Pessoa {
    private String ra;

    public Aluno() {
    }

    public Aluno(Long id, String nome, String email, String ra) {
        super(id, nome, email);
        this.ra = ra;
    }

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }
}

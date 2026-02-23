package br.edu.sga.service;

import br.edu.sga.exception.NotFoundException;
import br.edu.sga.model.Aluno;
import br.edu.sga.repository.AlunoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AlunoServiceTest {

    private AlunoService alunoService;

    @BeforeEach
    void setup() {
        AlunoRepository repository = new AlunoRepository() {
            private final List<Aluno> store = new ArrayList<>();
            private long seq = 1;

            @Override
            public Aluno save(Aluno aluno) {
                aluno.setId(seq++);
                store.add(aluno);
                return aluno;
            }

            @Override
            public Aluno update(Aluno aluno) {
                deleteById(aluno.getId());
                store.add(aluno);
                return aluno;
            }

            @Override
            public void deleteById(Long id) {
                store.removeIf(a -> a.getId().equals(id));
            }

            @Override
            public Optional<Aluno> findById(Long id) {
                return store.stream().filter(a -> a.getId().equals(id)).findFirst();
            }

            @Override
            public Optional<Aluno> findByRa(String ra) {
                return store.stream().filter(a -> a.getRa().equals(ra)).findFirst();
            }

            @Override
            public List<Aluno> findAll() {
                return new ArrayList<>(store);
            }
        };

        alunoService = new AlunoService(repository);
        alunoService.cadastrar(new Aluno(null, "Maria", "maria@sga.edu", "RA123"));
    }

    @Test
    void deveConsultarAlunoPorRa() {
        Aluno aluno = alunoService.consultarPorRa("RA123");
        assertEquals("Maria", aluno.getNome());
    }

    @Test
    void deveLancarExcecaoQuandoRaNaoExiste() {
        assertThrows(NotFoundException.class, () -> alunoService.consultarPorRa("RA999"));
    }
}

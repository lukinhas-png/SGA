package br.edu.sga.service;

import br.edu.sga.config.DatabaseConfig;
import br.edu.sga.config.TransactionManager;
import br.edu.sga.dto.MatriculaRequestDTO;
import br.edu.sga.exception.BusinessRuleException;
import br.edu.sga.model.Aluno;
import br.edu.sga.model.Disciplina;
import br.edu.sga.model.Professor;
import br.edu.sga.repository.AlunoRepository;
import br.edu.sga.repository.DisciplinaRepository;
import br.edu.sga.repository.MatriculaRepository;
import br.edu.sga.repository.ProfessorRepository;
import br.edu.sga.repository.jdbc.JdbcAlunoRepository;
import br.edu.sga.repository.jdbc.JdbcDisciplinaRepository;
import br.edu.sga.repository.jdbc.JdbcMatriculaRepository;
import br.edu.sga.repository.jdbc.JdbcProfessorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.Statement;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MatriculaServiceTest {

    private AlunoRepository alunoRepository;
    private DisciplinaRepository disciplinaRepository;
    private MatriculaRepository matriculaRepository;
    private MatriculaService matriculaService;

    @BeforeEach
    void setup() throws Exception {
        Properties p = new Properties();
        p.setProperty("db.url", "jdbc:h2:mem:sga;MODE=PostgreSQL;DB_CLOSE_DELAY=-1");
        p.setProperty("db.user", "sa");
        p.setProperty("db.password", "");

        DatabaseConfig config = new DatabaseConfig(p);
        try (Connection connection = config.getConnection(); Statement st = connection.createStatement()) {
            st.execute("DROP ALL OBJECTS");
            st.execute("CREATE TABLE professor (id BIGSERIAL PRIMARY KEY, nome VARCHAR(120), email VARCHAR(120), registro VARCHAR(30))");
            st.execute("CREATE TABLE aluno (id BIGSERIAL PRIMARY KEY, nome VARCHAR(120), email VARCHAR(120), ra VARCHAR(30))");
            st.execute("CREATE TABLE disciplina (id BIGSERIAL PRIMARY KEY, nome VARCHAR(120), carga_horaria INT, limite_vagas INT, professor_id BIGINT, FOREIGN KEY (professor_id) REFERENCES professor(id))");
            st.execute("CREATE TABLE matricula (id BIGSERIAL PRIMARY KEY, aluno_id BIGINT, disciplina_id BIGINT, data_matricula TIMESTAMP, status VARCHAR(20), FOREIGN KEY (aluno_id) REFERENCES aluno(id), FOREIGN KEY (disciplina_id) REFERENCES disciplina(id))");
        }

        alunoRepository = new JdbcAlunoRepository(config);
        ProfessorRepository professorRepository = new JdbcProfessorRepository(config);
        disciplinaRepository = new JdbcDisciplinaRepository(config);
        matriculaRepository = new JdbcMatriculaRepository();

        Professor professor = professorRepository.save(new Professor(null, "Docente", "doc@sga.edu", "PR-1"));
        alunoRepository.save(new Aluno(null, "Aluno", "aluno@sga.edu", "RA001"));
        disciplinaRepository.save(new Disciplina(null, "POO", 80, 1, professor.getId()));

        matriculaService = new MatriculaService(
                alunoRepository,
                disciplinaRepository,
                matriculaRepository,
                new TransactionManager(config)
        );
    }

    @Test
    void deveImpedirDuplicidadeDeMatricula() {
        MatriculaRequestDTO req = new MatriculaRequestDTO(1L, 1L);
        assertDoesNotThrow(() -> matriculaService.realizarMatricula(req));
        assertThrows(BusinessRuleException.class, () -> matriculaService.realizarMatricula(req));
    }

    @Test
    void deveImpedirMatriculaQuandoLimiteAtingido() {
        assertDoesNotThrow(() -> matriculaService.realizarMatricula(new MatriculaRequestDTO(1L, 1L)));

        alunoRepository.save(new Aluno(null, "Aluno 2", "aluno2@sga.edu", "RA002"));
        assertThrows(BusinessRuleException.class,
                () -> matriculaService.realizarMatricula(new MatriculaRequestDTO(2L, 1L)));
    }
}

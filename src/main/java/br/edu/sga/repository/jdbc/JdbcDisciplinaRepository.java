package br.edu.sga.repository.jdbc;

import br.edu.sga.config.DatabaseConfig;
import br.edu.sga.exception.DataAccessException;
import br.edu.sga.model.Disciplina;
import br.edu.sga.repository.DisciplinaRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

public class JdbcDisciplinaRepository implements DisciplinaRepository {
    private final DatabaseConfig databaseConfig;

    public JdbcDisciplinaRepository(DatabaseConfig databaseConfig) {
        this.databaseConfig = databaseConfig;
    }

    @Override
    public Disciplina save(Disciplina disciplina) {
        String sql = "INSERT INTO disciplina(nome, carga_horaria, limite_vagas, professor_id) VALUES (?, ?, ?, ?)";
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, disciplina.getNome());
            stmt.setInt(2, disciplina.getCargaHoraria());
            stmt.setInt(3, disciplina.getLimiteVagas());
            stmt.setLong(4, disciplina.getProfessorId());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    disciplina.setId(rs.getLong(1));
                }
            }
            return disciplina;
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao salvar disciplina", ex);
        }
    }

    @Override
    public Disciplina update(Disciplina disciplina) {
        String sql = "UPDATE disciplina SET nome=?, carga_horaria=?, limite_vagas=?, professor_id=? WHERE id=?";
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, disciplina.getNome());
            stmt.setInt(2, disciplina.getCargaHoraria());
            stmt.setInt(3, disciplina.getLimiteVagas());
            stmt.setLong(4, disciplina.getProfessorId());
            stmt.setLong(5, disciplina.getId());
            stmt.executeUpdate();
            return disciplina;
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao atualizar disciplina", ex);
        }
    }

    @Override
    public Optional<Disciplina> findById(Long id) {
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM disciplina WHERE id=?")) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Optional.of(new Disciplina(
                        rs.getLong("id"),
                        rs.getString("nome"),
                        rs.getInt("carga_horaria"),
                        rs.getInt("limite_vagas"),
                        rs.getLong("professor_id")
                ));
            }
            return Optional.empty();
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao buscar disciplina", ex);
        }
    }
}

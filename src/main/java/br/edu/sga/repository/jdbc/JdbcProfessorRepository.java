package br.edu.sga.repository.jdbc;

import br.edu.sga.config.DatabaseConfig;
import br.edu.sga.exception.DataAccessException;
import br.edu.sga.model.Professor;
import br.edu.sga.repository.ProfessorRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

public class JdbcProfessorRepository implements ProfessorRepository {
    private final DatabaseConfig databaseConfig;

    public JdbcProfessorRepository(DatabaseConfig databaseConfig) {
        this.databaseConfig = databaseConfig;
    }

    @Override
    public Professor save(Professor professor) {
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO professor(nome, email, registro) VALUES (?, ?, ?)", PreparedStatement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getEmail());
            stmt.setString(3, professor.getRegistro());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    professor.setId(rs.getLong(1));
                }
            }
            return professor;
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao salvar professor", ex);
        }
    }

    @Override
    public Professor update(Professor professor) {
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement("UPDATE professor SET nome=?, email=?, registro=? WHERE id=?")) {
            stmt.setString(1, professor.getNome());
            stmt.setString(2, professor.getEmail());
            stmt.setString(3, professor.getRegistro());
            stmt.setLong(4, professor.getId());
            stmt.executeUpdate();
            return professor;
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao atualizar professor", ex);
        }
    }

    @Override
    public Optional<Professor> findById(Long id) {
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM professor WHERE id=?")) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Optional.of(new Professor(rs.getLong("id"), rs.getString("nome"), rs.getString("email"), rs.getString("registro")));
            }
            return Optional.empty();
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao buscar professor", ex);
        }
    }
}

package br.edu.sga.repository.jdbc;

import br.edu.sga.config.DatabaseConfig;
import br.edu.sga.exception.DataAccessException;
import br.edu.sga.model.Aluno;
import br.edu.sga.repository.AlunoRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class JdbcAlunoRepository implements AlunoRepository {
    private final DatabaseConfig databaseConfig;

    public JdbcAlunoRepository(DatabaseConfig databaseConfig) {
        this.databaseConfig = databaseConfig;
    }

    @Override
    public Aluno save(Aluno aluno) {
        String sql = "INSERT INTO aluno(nome, email, ra) VALUES (?, ?, ?)";
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getRa());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    aluno.setId(rs.getLong(1));
                }
            }
            return aluno;
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao salvar aluno", ex);
        }
    }

    @Override
    public Aluno update(Aluno aluno) {
        String sql = "UPDATE aluno SET nome=?, email=?, ra=? WHERE id=?";
        try (var conn = databaseConfig.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, aluno.getNome());
            stmt.setString(2, aluno.getEmail());
            stmt.setString(3, aluno.getRa());
            stmt.setLong(4, aluno.getId());
            stmt.executeUpdate();
            return aluno;
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao atualizar aluno", ex);
        }
    }

    @Override
    public void deleteById(Long id) {
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement("DELETE FROM aluno WHERE id=?")) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao excluir aluno", ex);
        }
    }

    @Override
    public Optional<Aluno> findById(Long id) {
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM aluno WHERE id=?")) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            return rs.next() ? Optional.of(map(rs)) : Optional.empty();
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao consultar aluno por id", ex);
        }
    }

    @Override
    public Optional<Aluno> findByRa(String ra) {
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM aluno WHERE ra=?")) {
            stmt.setString(1, ra);
            ResultSet rs = stmt.executeQuery();
            return rs.next() ? Optional.of(map(rs)) : Optional.empty();
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao consultar aluno por RA", ex);
        }
    }

    @Override
    public List<Aluno> findAll() {
        try (var conn = databaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM aluno");
             ResultSet rs = stmt.executeQuery()) {
            List<Aluno> alunos = new ArrayList<>();
            while (rs.next()) {
                alunos.add(map(rs));
            }
            return alunos;
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao listar alunos", ex);
        }
    }

    private Aluno map(ResultSet rs) throws Exception {
        return new Aluno(rs.getLong("id"), rs.getString("nome"), rs.getString("email"), rs.getString("ra"));
    }
}

package br.edu.sga.repository.jdbc;

import br.edu.sga.exception.DataAccessException;
import br.edu.sga.model.Matricula;
import br.edu.sga.model.StatusMatricula;
import br.edu.sga.repository.MatriculaRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

public class JdbcMatriculaRepository implements MatriculaRepository {
    @Override
    public Matricula save(Connection connection, Matricula matricula) {
        String sql = "INSERT INTO matricula(aluno_id, disciplina_id, data_matricula, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            stmt.setLong(1, matricula.getAlunoId());
            stmt.setLong(2, matricula.getDisciplinaId());
            stmt.setTimestamp(3, java.sql.Timestamp.valueOf(matricula.getDataMatricula()));
            stmt.setString(4, matricula.getStatus().name());
            stmt.executeUpdate();
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    matricula.setId(rs.getLong(1));
                }
            }
            return matricula;
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao salvar matrícula", ex);
        }
    }

    @Override
    public void cancel(Connection connection, Long alunoId, Long disciplinaId) {
        String sql = "UPDATE matricula SET status='CANCELADA' WHERE aluno_id=? AND disciplina_id=? AND status='ATIVA'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, alunoId);
            stmt.setLong(2, disciplinaId);
            stmt.executeUpdate();
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao cancelar matrícula", ex);
        }
    }

    @Override
    public boolean existsActiveEnrollment(Connection connection, Long alunoId, Long disciplinaId) {
        String sql = "SELECT 1 FROM matricula WHERE aluno_id=? AND disciplina_id=? AND status='ATIVA'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, alunoId);
            stmt.setLong(2, disciplinaId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao validar duplicidade de matrícula", ex);
        }
    }

    @Override
    public int countActiveByDisciplina(Connection connection, Long disciplinaId) {
        String sql = "SELECT COUNT(1) total FROM matricula WHERE disciplina_id=? AND status='ATIVA'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, disciplinaId);
            ResultSet rs = stmt.executeQuery();
            rs.next();
            return rs.getInt("total");
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao contar matrículas ativas", ex);
        }
    }

    @Override
    public Optional<Matricula> findActive(Connection connection, Long alunoId, Long disciplinaId) {
        String sql = "SELECT * FROM matricula WHERE aluno_id=? AND disciplina_id=? AND status='ATIVA'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, alunoId);
            stmt.setLong(2, disciplinaId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return Optional.of(new Matricula(
                        rs.getLong("id"),
                        rs.getLong("aluno_id"),
                        rs.getLong("disciplina_id"),
                        rs.getTimestamp("data_matricula").toLocalDateTime(),
                        StatusMatricula.valueOf(rs.getString("status"))
                ));
            }
            return Optional.empty();
        } catch (Exception ex) {
            throw new DataAccessException("Erro ao consultar matrícula", ex);
        }
    }
}

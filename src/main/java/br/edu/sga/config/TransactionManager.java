package br.edu.sga.config;

import br.edu.sga.exception.DataAccessException;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.function.Function;

public class TransactionManager {
    private final DatabaseConfig databaseConfig;

    public TransactionManager(DatabaseConfig databaseConfig) {
        this.databaseConfig = databaseConfig;
    }

    public <T> T executeInTransaction(Function<Connection, T> callback) {
        try (Connection connection = databaseConfig.getConnection()) {
            connection.setAutoCommit(false);
            try {
                T result = callback.apply(connection);
                connection.commit();
                return result;
            } catch (Exception ex) {
                connection.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw new DataAccessException("Erro transacional", ex);
        }
    }
}

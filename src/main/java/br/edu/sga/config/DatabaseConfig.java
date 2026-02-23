package br.edu.sga.config;

import br.edu.sga.exception.DataAccessException;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DatabaseConfig {
    private final Properties properties = new Properties();

    public DatabaseConfig() {
        this(loadDefaultProperties());
    }

    public DatabaseConfig(Properties customProperties) {
        properties.putAll(customProperties);
    }

    public Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    properties.getProperty("db.url"),
                    properties.getProperty("db.user"),
                    properties.getProperty("db.password")
            );
        } catch (Exception ex) {
            throw new DataAccessException("Falha ao obter conexão com banco de dados", ex);
        }
    }

    private static Properties loadDefaultProperties() {
        Properties props = new Properties();
        try (InputStream in = DatabaseConfig.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (in == null) {
                throw new IllegalStateException("Arquivo application.properties não encontrado");
            }
            props.load(in);
            return props;
        } catch (IOException ex) {
            throw new IllegalStateException("Erro ao carregar configurações de banco", ex);
        }
    }
}

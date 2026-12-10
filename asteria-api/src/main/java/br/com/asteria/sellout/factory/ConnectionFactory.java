package br.com.asteria.sellout.factory; // O package deve ser o do seu projeto

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    // As credenciais vêm de variáveis de ambiente, para nunca ficarem no código:
    // DB_URL (opcional), DB_USER e DB_PASSWORD. Veja o README.
    private static final String URL = env("DB_URL", "jdbc:oracle:thin:@oracle.fiap.com.br:1521:orcl");
    private static final String USER = env("DB_USER", "");
    private static final String PASSWORD = env("DB_PASSWORD", "");

    private static String env(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }

    public static Connection getConnection() throws SQLException {
        // Carrega o driver do Oracle
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC da Oracle não encontrado!");
            e.printStackTrace();
            throw new SQLException("Driver não encontrado", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
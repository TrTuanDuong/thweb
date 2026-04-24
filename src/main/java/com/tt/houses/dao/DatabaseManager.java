package com.tt.houses.dao;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;

public final class DatabaseManager {
    private static final String JDBC_URL = buildJdbcUrl();
    private static final String DB_USER = env("DB_USER", "postgres");
    private static final String DB_PASSWORD = env("DB_PASSWORD", "");
    private static volatile boolean initialized = false;

    private DatabaseManager() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException("Khong nap duoc PostgreSQL JDBC driver", ex);
        }
        return DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
    }

    public static synchronized void initialize() {
        if (initialized) {
            return;
        }

        try (Connection connection = getConnection()) {
            runSchemaSql(connection);
            initialized = true;
        } catch (Exception ex) {
            throw new RuntimeException("Khong the khoi tao CSDL", ex);
        }
    }

    private static String buildJdbcUrl() {
        String host = env("DB_HOST", "localhost");
        String port = env("DB_PORT", "5432");
        String database = env("DB_NAME", "house_search_db");
        return "jdbc:postgresql://" + host + ":" + port + "/" + database;
    }

    private static String env(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value.trim();
    }

    private static void runSchemaSql(Connection connection) throws Exception {
        InputStream inputStream = DatabaseManager.class.getClassLoader().getResourceAsStream("schema.sql");
        if (inputStream == null) {
            throw new IllegalStateException("Khong tim thay file schema.sql");
        }

        String sql;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            sql = reader.lines().collect(Collectors.joining("\n"));
        }

        String[] statements = sql.split(";");
        try (Statement statement = connection.createStatement()) {
            for (String item : statements) {
                String command = item.trim();
                if (!command.isEmpty()) {
                    statement.execute(command);
                }
            }
        }
    }
}

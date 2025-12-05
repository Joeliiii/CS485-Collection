package com.example.collection.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {

    private static final String URL =
            System.getenv().getOrDefault("DB_URL",
                    "jdbc:mariadb://localhost:3306/games_collection");

    private static final String USER =
            System.getenv().getOrDefault("DB_USER", "root");

    private static final String PASS =
            System.getenv().getOrDefault("DB_PASS", "password");

    static {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MariaDB JDBC driver not found!", e);
        }
    }

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}

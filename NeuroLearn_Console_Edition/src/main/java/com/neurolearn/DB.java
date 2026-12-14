package com.neurolearn;

import java.sql.*;

public final class DB {
    // Change these two values to match your local MySQL installation.
    public static final String USER = "root";
    public static final String PASSWORD = System.getenv().getOrDefault("NEUROLEARN_DB_PASSWORD", "");
    private static final String URL = "jdbc:mysql://localhost:3306/neurolearn?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    private DB() {}
    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

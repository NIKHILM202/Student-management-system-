package com.nikhil.sms.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public final class DBConnection {
    private static final String CONFIG_FILE = "/db.properties";

    private DBConnection() { }

    public static Connection getConnection() throws SQLException {
        Properties properties = new Properties();

        try (InputStream input = DBConnection.class.getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new IllegalStateException(
                        "Database configuration not found. Copy db.properties.example "
                        + "to db.properties and update your MySQL credentials.");
            }
            properties.load(input);
        } catch (IOException exception) {
            throw new IllegalStateException("Could not read database configuration.", exception);
        }

        String url = properties.getProperty("db.url");
        String username = properties.getProperty("db.username");
        String password = properties.getProperty("db.password");

        if (url == null || username == null || password == null) {
            throw new IllegalStateException("Database configuration is incomplete.");
        }

        return DriverManager.getConnection(url, username, password);
    }
}
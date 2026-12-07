package io.github.davideviola.model.dao;

import io.github.davideviola.model.domain.Ruolo;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnectionFactory {

    private static Connection connection;

    private ConnectionFactory() {
    }

    static {
        try {
            Properties properties = loadProperties();

            String connectionUrl = properties.getProperty("CONNECTION_URL");
            String user = properties.getProperty("LOGIN_USER");
            String pass = properties.getProperty("LOGIN_PASS");

            connection = DriverManager.getConnection(connectionUrl, user, pass);
        } catch (IOException | SQLException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private static Properties loadProperties() throws IOException {
        Properties properties = new Properties();
        try (InputStream input = ConnectionFactory.class.getClassLoader()
                .getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new IOException("db.properties non trovato nel classpath");
            }
            properties.load(input);
        }
        return properties;
    }

    public static Connection getConnection() {
        return connection;
    }

    public static void changeRole(Ruolo ruolo) throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }

        try {
            Properties properties = loadProperties();
            String connectionUrl = properties.getProperty("CONNECTION_URL");
            String user;
            String pass;

            if (ruolo == Ruolo.GESTORE) {
                user = properties.getProperty("GESTORE_USER");
                pass = properties.getProperty("GESTORE_PASS");
            } else if (ruolo == Ruolo.UTENTE) {
                user = properties.getProperty("UTENTE_USER");
                pass = properties.getProperty("UTENTE_PASS");
            } else {
                user = properties.getProperty("LOGIN_USER");
                pass = properties.getProperty("LOGIN_PASS");
            }

            connection = DriverManager.getConnection(connectionUrl, user, pass);
        } catch (IOException e) {
            throw new SQLException("Errore nella lettura di db.properties", e);
        }
    }
}
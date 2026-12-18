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
    private static Ruolo currentRole;

    private ConnectionFactory() {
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

    private static Connection openConnection(Ruolo ruolo) throws SQLException {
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

            return DriverManager.getConnection(connectionUrl, user, pass);
        } catch (IOException e) {
            throw new SQLException("Errore nella lettura di db.properties", e);
        }
    }

    public static synchronized Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = openConnection(currentRole);
        }
        return connection;
    }

    public static synchronized void changeRole(Ruolo ruolo) throws SQLException {
        Connection newConnection = openConnection(ruolo);
        Connection oldConnection = connection;
        connection = newConnection;
        currentRole = ruolo;

        if (oldConnection != null) {
            try {
                if (!oldConnection.isClosed()) {
                    oldConnection.close();
                }
            } catch (SQLException ignored) {
                // La nuova connessione e' gia' attiva
            }
        }
    }

    public static synchronized void closeConnection() {
        if (connection != null) {
            try {
                if (!connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException ignored) {
                // Chiusura in fase di terminazione
            } finally {
                connection = null;
                currentRole = null;
            }
        }
    }
}

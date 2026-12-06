package sn.isi.biblio.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DataBaseConnection {

    private static final Properties properties =
            loadProperties();

    // Constructeur privé
    private DataBaseConnection() {
    }

    // Lecture du fichier db.properties
    private static Properties loadProperties() {

        Properties props = new Properties();

        try (InputStream input =
                     DataBaseConnection.class
                             .getClassLoader()
                             .getResourceAsStream("db.properties")) {

            if (input == null) {
                throw new IllegalArgumentException(
                        "Fichier db.properties introuvable."
                );
            }

            props.load(input);

            return props;

        } catch (IOException e) {
            throw new IllegalArgumentException(
                    "Erreur de lecture de db.properties.", e
            );
        }
    }

    // Établir la connexion avec mysql
    public static Connection getConnection()
            throws SQLException {

        String url = properties.getProperty("db.url");
        String user = properties.getProperty("db.user");
        String password = properties.getProperty("db.password");

        if (url == null || user == null || password == null) {
            throw new IllegalArgumentException(
                    "Paramètres de connexion manquants."
            );
        }

        return DriverManager.getConnection(
                url,
                user,
                password
        );
    }
}
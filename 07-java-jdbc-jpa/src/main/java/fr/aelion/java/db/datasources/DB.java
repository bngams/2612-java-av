package fr.aelion.java.db.datasources;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Point d'acces JDBC "brut" a la base H2 (singleton de connexion).
 *
 * Base fichier : ./data/aelion-db.mv.db (a la racine du projet).
 * AUTO_SERVER=TRUE : plusieurs process peuvent ouvrir la base en meme temps
 * (le programme + la console H2 + IntelliJ Database par exemple).
 */
public class DB {

    public static final String URL = "jdbc:h2:./data/aelion-db;AUTO_SERVER=TRUE";
    public static final String USER = "sa";
    public static final String PASSWORD = "";

    private static Connection conn;

    private DB() {
    }

    public static Connection getConn() {
        try {
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (SQLException e) {
            // impossible de continuer sans base : on remonte une exception non checkee
            throw new RuntimeException("Connexion a la base impossible", e);
        }
        return conn;
    }

    public static void close() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}

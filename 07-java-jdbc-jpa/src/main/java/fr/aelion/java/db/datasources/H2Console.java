package fr.aelion.java.db.datasources;

import org.h2.tools.Server;

import java.sql.SQLException;

/**
 * Demarre la console web H2 (embarquee dans le jar h2).
 *
 * Ouvrir http://localhost:8082 puis se connecter avec :
 *   JDBC URL : jdbc:h2:./data/aelion-db;AUTO_SERVER=TRUE   (voir DB.URL)
 *   User     : sa
 *   Password : (vide)
 *
 * Peut aussi etre lancee seule (clic droit > Run 'H2Console.main()').
 */
public class H2Console {

    public static final int PORT = 8082;

    private static Server server;

    private H2Console() {
    }

    public static void start() {
        try {
            server = Server.createWebServer("-web", "-webPort", String.valueOf(PORT)).start();
            System.out.println("Console H2 : " + server.getURL());
            System.out.println("  JDBC URL : " + DB.URL + " / user : " + DB.USER);
        } catch (SQLException e) {
            throw new RuntimeException("Impossible de demarrer la console H2", e);
        }
    }

    public static void stop() {
        if (server != null) {
            server.stop();
        }
    }

    public static void main(String[] args) {
        start();
    }
}

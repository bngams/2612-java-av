package fr.aelion.java.db;

import fr.aelion.java.db.datasources.DB;
import fr.aelion.java.db.datasources.H2Console;
import fr.aelion.java.db.datasources.JPA;
import fr.aelion.java.db.demos.JdbcDemo;
import fr.aelion.java.db.demos.OrmDemo;
import fr.aelion.java.db.demos.RepositoryDemo;

import java.util.Scanner;

/**
 * Lance les 3 demos sur la meme base H2, puis laisse la console H2 ouverte
 * pour aller voir la table "contacts" dans le navigateur.
 */
public class Main {

    public static void main(String[] args) throws Exception {
        H2Console.start();

        JdbcDemo.run();        // 1. JDBC + DAO
        OrmDemo.run();         // 2. ORM JPA / Hibernate
        RepositoryDemo.run();  // 3. Repository generique

        System.out.println("\nConsole H2 ouverte sur http://localhost:" + H2Console.PORT
                + " -> Entree pour quitter");
        new Scanner(System.in).nextLine();

        JPA.close();
        DB.close();
        H2Console.stop();
    }
}

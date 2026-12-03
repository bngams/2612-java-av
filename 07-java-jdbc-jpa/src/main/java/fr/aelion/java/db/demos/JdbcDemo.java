package fr.aelion.java.db.demos;

import fr.aelion.java.db.dao.ContactDAO;
import fr.aelion.java.db.entities.Contact;

import java.sql.SQLException;

/**
 * 1) JDBC brut via un DAO : SQL ecrit a la main, mapping manuel.
 */
public class JdbcDemo {

    public static void run() throws SQLException {
        System.out.println("\n===== 1. JDBC + DAO =====");
        ContactDAO dao = new ContactDAO();

        dao.createTable();
        dao.deleteAll(); // repartir d'une table vide a chaque lancement

        Contact alice = dao.insert(new Contact("Alice Martin", "alice@mail.fr"));
        dao.insert(new Contact("Bob Durand", "bob@mail.fr"));
        System.out.println("Insere : " + alice);

        alice.setEmail("alice.martin@mail.fr");
        dao.update(alice);

        System.out.println("findById(" + alice.getId() + ") : " + dao.findById(alice.getId()));
        System.out.println("findAll :");
        dao.findAll().forEach(c -> System.out.println("  " + c));
    }

    public static void main(String[] args) throws SQLException {
        run();
    }
}

package fr.aelion.java.db.datasources;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Map;

/**
 * Point d'acces JPA / ORM.
 *
 * EntityManagerFactory : couteux a creer, un seul pour toute l'application.
 * EntityManager        : leger, un par "unite de travail" (requete, transaction...).
 */
public class JPA {

    private static final String PERSISTENCE_UNIT = "aelion-pu";

    private static EntityManagerFactory emf;

    private JPA() {
    }

    public static EntityManagerFactory getEmf() {
        if (emf == null) {
            // on surcharge l'URL du persistence.xml pour partager la meme base que JDBC
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT,
                    Map.of("jakarta.persistence.jdbc.url", DB.URL));
        }
        return emf;
    }

    public static EntityManager createEntityManager() {
        return getEmf().createEntityManager();
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}

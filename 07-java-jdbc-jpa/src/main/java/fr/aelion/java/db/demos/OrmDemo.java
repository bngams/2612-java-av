package fr.aelion.java.db.demos;

import fr.aelion.java.db.datasources.JPA;
import fr.aelion.java.db.entities.Contact;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

/**
 * 2) ORM avec JPA/Hibernate "a la main" : on manipule des objets,
 * Hibernate genere le SQL (visible dans la console grace a show_sql).
 */
public class OrmDemo {

    public static void run() {
        System.out.println("\n===== 2. ORM (JPA / Hibernate) =====");

        try (EntityManager em = JPA.createEntityManager()) {
            EntityTransaction tx = em.getTransaction();

            // --- CREATE : persist => INSERT
            tx.begin();
            Contact charlie = new Contact("Charlie Petit", "charlie@mail.fr");
            em.persist(charlie);
            tx.commit();
            System.out.println("persist : " + charlie); // l'id a ete renseigne

            // --- UPDATE : l'entite est "managed", un simple setter suffit (dirty checking)
            tx.begin();
            charlie.setName("Charlie PETIT");
            tx.commit(); // => UPDATE automatique, sans appel explicite

            // --- READ : find par cle primaire
            Contact found = em.find(Contact.class, charlie.getId());
            System.out.println("find : " + found);

            // --- READ : requete JPQL (on interroge des entites, pas des tables)
            List<Contact> contacts = em
                    .createQuery("SELECT c FROM Contact c ORDER BY c.name", Contact.class)
                    .getResultList();
            System.out.println("JPQL (vois aussi les contacts inseres en JDBC) :");
            contacts.forEach(c -> System.out.println("  " + c));

            // --- DELETE : remove => DELETE
            tx.begin();
            em.remove(found);
            tx.commit();
            System.out.println("remove : " + found.getName() + " supprime");
        }
    }

    public static void main(String[] args) {
        run();
        JPA.close();
    }
}

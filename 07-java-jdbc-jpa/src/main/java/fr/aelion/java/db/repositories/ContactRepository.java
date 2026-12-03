package fr.aelion.java.db.repositories;

import fr.aelion.java.db.entities.Contact;

import java.util.List;
import java.util.Optional;

/**
 * Repository concret : herite de tout le CRUD generique
 * et ajoute les requetes "metier" propres aux contacts (en JPQL).
 */
public class ContactRepository extends JpaCrudRepository<Contact, Integer> {

    public ContactRepository() {
        super(Contact.class);
    }

    public Optional<Contact> findByEmail(String email) {
        return query(em -> em
                .createQuery("SELECT c FROM Contact c WHERE c.email = :email", Contact.class)
                .setParameter("email", email)
                .getResultStream()
                .findFirst());
    }

    public List<Contact> searchByName(String part) {
        return query(em -> em
                .createQuery("SELECT c FROM Contact c WHERE LOWER(c.name) LIKE :part ORDER BY c.name",
                        Contact.class)
                .setParameter("part", "%" + part.toLowerCase() + "%")
                .getResultList());
    }
}

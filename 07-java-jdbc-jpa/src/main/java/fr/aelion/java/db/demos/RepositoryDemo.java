package fr.aelion.java.db.demos;

import fr.aelion.java.db.datasources.JPA;
import fr.aelion.java.db.entities.Contact;
import fr.aelion.java.db.repositories.ContactRepository;

/**
 * 3) Pattern Repository : le code metier ne voit plus ni SQL, ni EntityManager,
 * ni transaction. Il parle a une "collection" d'entites.
 */
public class RepositoryDemo {

    public static void run() {
        System.out.println("\n===== 3. Repository =====");
        ContactRepository repo = new ContactRepository();

        Contact diane = repo.save(new Contact("Diane Roux", "diane@mail.fr"));
        repo.save(new Contact("Eric Blanc", "eric@mail.fr"));
        System.out.println("save : " + diane);

        diane.setName("Diane ROUX");
        repo.save(diane); // id present => UPDATE

        System.out.println("count : " + repo.count());
        System.out.println("findByEmail : " + repo.findByEmail("eric@mail.fr"));
        System.out.println("searchByName('ar') : " + repo.searchByName("ar"));

        repo.deleteById(diane.getId());
        System.out.println("findAll apres suppression :");
        repo.findAll().forEach(c -> System.out.println("  " + c));
    }

    public static void main(String[] args) {
        run();
        JPA.close();
    }
}

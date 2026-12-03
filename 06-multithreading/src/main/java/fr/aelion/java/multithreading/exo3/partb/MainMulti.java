package fr.aelion.java.multithreading.exo3.partb;

import java.util.List;

/**
 * Bonus : plusieurs producteurs et consommateurs.
 * Avec notify() seul, un producteur peut réveiller un autre producteur
 * (au lieu d'un consommateur) et tout le monde peut finir en WAITING (blocage).
 * notifyAll() réveille tous les threads en attente : chacun revérifie sa condition (while).
 */
public class MainMulti {
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();

        List<Thread> threads = List.of(
                new ProducerThread(resource, "Producteur-1"),
                new ProducerThread(resource, "Producteur-2"),
                new ConsumerThread(resource, "Consommateur-1"),
                new ConsumerThread(resource, "Consommateur-2")
        );

        threads.forEach(Thread::start);
        for (Thread t : threads) {
            t.join();
        }

        System.out.println("Fin : 10 valeurs produites, 10 consommées.");
    }
}

package fr.aelion.java.multithreading.exo3.partb;

/**
 * Partie B : coordination avec wait() / notify().
 * Buffer à une seule case : le producteur attend qu'elle soit vide,
 * le consommateur attend qu'elle soit pleine.
 */
public class SharedResource {
    private boolean available = false;
    private int data = 0;

    public synchronized void produce(int value) {
        // while (et non if) : on revérifie la condition au réveil (spurious wakeup, notifyAll...)
        while (available) {
            try {
                wait(); // libère le verrou -> WAITING
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        data = value;
        available = true;
        System.out.println(Thread.currentThread().getName() + " produit : " + value);
        notifyAll(); // Bonus : notifyAll() est plus sûr que notify() avec plusieurs producteurs/consommateurs
    }

    public synchronized int consume() {
        while (!available) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        available = false;
        System.out.println(Thread.currentThread().getName() + " consomme : " + data);
        notifyAll();
        return data;
    }
}

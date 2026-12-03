package fr.aelion.java.multithreading.exo3.partb;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();

        Thread producer = new ProducerThread(resource);
        Thread consumer = new ConsumerThread(resource);

        System.out.println("État initial du producteur : " + producer.getState()); // NEW

        producer.start();
        consumer.start();

        // Bonus : observer les états en cours d'exécution
        while (producer.isAlive() || consumer.isAlive()) {
            System.out.println("  [états] producteur=" + producer.getState()
                    + " consommateur=" + consumer.getState()); // RUNNABLE / WAITING / TIMED_WAITING / BLOCKED
            Thread.sleep(300);
        }

        producer.join();
        consumer.join();

        System.out.println("État final : producteur=" + producer.getState()
                + " consommateur=" + consumer.getState()); // TERMINATED
        System.out.println("Fin du traitement producteur-consommateur.");
    }
}

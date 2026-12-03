package fr.aelion.java.multithreading.exo3.parta;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();

        Thread t1 = new WorkerThread(resource, "Thread-A");
        Thread t2 = new WorkerThread(resource, "Thread-B");

        System.out.println("État initial de t1 : " + t1.getState()); // NEW

        t1.start();
        Thread.sleep(100);
        t2.start();
        Thread.sleep(50); // laisse le temps à t2 de tenter d'obtenir le verrou

        System.out.println("État de t1 : " + t1.getState()); // TIMED_WAITING (sleep dans la section critique)
        System.out.println("État de t2 : " + t2.getState()); // BLOCKED (verrou détenu par t1)

        t1.join();
        System.out.println("État de t1 après join : " + t1.getState()); // TERMINATED
        t2.join();
        System.out.println("État de t2 après join : " + t2.getState()); // TERMINATED

        System.out.println("Fin des threads");
    }
}

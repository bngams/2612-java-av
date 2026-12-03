package fr.aelion.java.multithreading.exo1;

public class Main {

    static void main() {
        MyThread myThread = new MyThread("Thread-01");
        myThread.start();

        Thread anotherThread = new Thread(() -> System.out.println("another thread"));
        anotherThread.start();

        System.out.println("myThread started");

        try {
            myThread.join();
            anotherThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Threads done");
    }

}

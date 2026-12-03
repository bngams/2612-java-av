package fr.aelion.java.multithreading.exo3.partb;

public class ConsumerThread extends Thread {
    private final SharedResource resource;

    public ConsumerThread(SharedResource resource) {
        this(resource, "Consommateur");
    }

    public ConsumerThread(SharedResource resource, String name) {
        super(name);
        this.resource = resource;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            resource.consume();
            try {
                Thread.sleep(800);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

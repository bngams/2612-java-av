package fr.aelion.java.multithreading.exo3.partb;

public class ProducerThread extends Thread {
    private final SharedResource resource;

    public ProducerThread(SharedResource resource) {
        this(resource, "Producteur");
    }

    public ProducerThread(SharedResource resource, String name) {
        super(name);
        this.resource = resource;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            resource.produce(i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

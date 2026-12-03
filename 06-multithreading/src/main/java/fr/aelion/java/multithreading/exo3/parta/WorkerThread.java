package fr.aelion.java.multithreading.exo3.parta;

public class WorkerThread extends Thread {
    private final SharedResource resource;

    public WorkerThread(SharedResource resource, String name) {
        super(name);
        this.resource = resource;
    }

    @Override
    public void run() {
        resource.access(getName());
    }
}

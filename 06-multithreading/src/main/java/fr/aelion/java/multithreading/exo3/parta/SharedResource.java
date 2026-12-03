package fr.aelion.java.multithreading.exo3.parta;

/**
 * Partie A : exclusion mutuelle avec synchronized seul.
 * Un seul thread à la fois peut exécuter access() sur une même instance.
 */
public class SharedResource {

    public String something;

    // /!\ sync getters/setters vs. atomic types
    public synchronized String getSomething() {
        return something;
    }

    // /!\ sync getters/setters vs. atomic types
    public synchronized void setSomething(String something) {
        this.something = something;
    }

    public synchronized void access(String name) {
        System.out.println(name + " entre dans la section critique.");
        try {
            Thread.sleep(1000); // simulation d'un traitement long -> TIMED_WAITING
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(name + " sort de la section critique.");
    }

    // We can sync any object in a code block
    public void anotherAccess(String name) {
        synchronized(this) {
            // ...
        }
    }


}

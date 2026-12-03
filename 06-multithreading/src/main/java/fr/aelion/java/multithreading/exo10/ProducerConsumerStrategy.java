package fr.aelion.java.multithreading.exo10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Stratégie B : producteur-consommateur.
 * - 1 thread lit le fichier séquentiellement (une seule lecture, I/O optimal) et remplit une BlockingQueue
 * - N workers consomment la queue, filtrent, et écrivent directement dans un BufferedWriter protégé par un Lock
 * + intéressant quand le traitement par ligne est coûteux (le calcul est parallélisé, pas la lecture)
 * - l'ordre des lignes en sortie n'est plus garanti
 * - le Lock d'écriture est un point de contention
 */
public class ProducerConsumerStrategy {
    /** "Pilule empoisonnée" : signale aux workers qu'il n'y a plus rien à lire. */
    private static final String POISON_PILL = "\u0000EOF";

    private final int workers;

    public ProducerConsumerStrategy(int workers) {
        this.workers = workers;
    }

    public void run(Path input, Path output) throws IOException, InterruptedException {
        // capacité bornée : si les workers sont lents, put() bloque le lecteur (back-pressure)
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(100);
        Lock writeLock = new ReentrantLock();
        AtomicInteger written = new AtomicInteger();

        try (BufferedWriter writer = Files.newBufferedWriter(output);
             ExecutorService pool = Executors.newFixedThreadPool(workers + 1)) {

            // producteur
            pool.submit(() -> {
                try (BufferedReader reader = Files.newBufferedReader(input)) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        queue.put(line); // bloque si la queue est pleine
                    }
                } catch (IOException e) {
                    throw new UncheckedIOException(e);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    // une pilule par worker, même en cas d'erreur, pour qu'aucun ne reste bloqué sur take().
                    // put() et non offer() : si la queue est pleine, offer() échoue SANS bloquer
                    // -> pilule perdue -> workers bloqués pour toujours (deadlock).
                    for (int i = 0; i < workers; i++) {
                        try {
                            queue.put(POISON_PILL);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                }
                return null;
            });

            // consommateurs
            for (int i = 0; i < workers; i++) {
                pool.submit(() -> {
                    while (true) {
                        String line = queue.take(); // bloque si la queue est vide (WAITING)
                        if (line == POISON_PILL) { // comparaison de référence voulue
                            return null;
                        }
                        if (LineFilter.isEven(line)) {
                            writeLock.lock(); // BufferedWriter n'est pas thread-safe
                            try {
                                writer.write(line);
                                writer.newLine();
                                written.incrementAndGet();
                            } finally {
                                writeLock.unlock();
                            }
                        }
                    }
                });
            }
        } // close() du pool attend les tâches, puis close() du writer flushe le fichier

        System.out.printf("  [B] 1 lecteur + %d workers -> %d lignes écrites (ordre non garanti)%n",
                workers, written.get());
    }
}

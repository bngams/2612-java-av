package fr.aelion.java.multithreading.exo10;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Stream;

/**
 * Stratégie A : découpage logique du fichier en blocs de lignes, un Callable par bloc.
 * Chaque tâche ouvre le fichier et lit sa portion avec Files.lines().skip().limit().
 * + ordre conservé, aucune synchronisation (chaque tâche a sa propre liste)
 * - skip() relit le début du fichier : le dernier bloc parcourt tout le fichier (O(n²/blocs) lectures)
 * - N ouvertures du même fichier -> contention sur le disque
 */
public class BlockStrategy {
    private final int blockSize;

    public BlockStrategy(int blockSize) {
        this.blockSize = blockSize;
    }

    public void run(Path input, Path output) throws IOException, InterruptedException, ExecutionException {
        long totalLines;
        try (Stream<String> lines = Files.lines(input)) {
            totalLines = lines.count();
        }
        int blocks = (int) Math.ceil((double) totalLines / blockSize);

        List<Future<List<String>>> futures = new ArrayList<>();
        try (ExecutorService executor = Executors.newFixedThreadPool(blocks)) {
            for (int b = 0; b < blocks; b++) {
                long start = (long) b * blockSize;
                futures.add(executor.submit(readBlock(input, start, blockSize)));
            }

            // agrégation en mémoire puis écriture séquentielle unique
            List<String> result = new ArrayList<>();
            for (Future<List<String>> f : futures) {
                result.addAll(f.get());
            }
            Files.write(output, result);
            System.out.printf("  [A] %d blocs de %d lignes -> %d lignes écrites%n", blocks, blockSize, result.size());
        }
    }

    private Callable<List<String>> readBlock(Path input, long start, int size) {
        return () -> {
            try (Stream<String> lines = Files.lines(input)) {
                return lines.skip(start).limit(size).filter(LineFilter::isEven).toList();
            }
        };
    }
}

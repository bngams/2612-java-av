package fr.aelion.java.multithreading.exo9;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Stream;

/**
 * Exercice 9 : un thread par fichier, filtre des lignes paires, fusion dans output/output.txt.
 * À lancer depuis la racine du module (06-multithreading).
 */
public class Main {
    public static void main(String[] args) throws IOException, InterruptedException, ExecutionException {
        Path inputDir = Paths.get("src", "main", "resources");
        Path output = Paths.get("output", "output.txt");

        // Files.walk : on découvre les fichiers fileN.txt au lieu de les coder en dur
        List<Path> files;
        try (Stream<Path> paths = Files.walk(inputDir, 1)) {
            files = paths.filter(p -> p.getFileName().toString().matches("file\\d+\\.txt"))
                    .sorted()
                    .toList();
        }

        // un thread par fichier
        List<Future<List<String>>> futures = new ArrayList<>();
        try (ExecutorService executor = Executors.newFixedThreadPool(files.size())) {
            for (Path file : files) {
                futures.add(executor.submit(new FileReaderTask(file)));
            }

            // fusion : get() bloque jusqu'au résultat ; parcourir les futures dans l'ordre
            // de soumission garde l'ordre des fichiers, quel que soit le thread qui finit en premier
            List<String> merged = new ArrayList<>();
            for (Future<List<String>> future : futures) {
                merged.addAll(future.get());
            }

            // écriture séquentielle unique : pas d'accès concurrent au fichier de sortie
            Files.createDirectories(output.getParent());
            Files.write(output, merged);
            System.out.println(merged.size() + " lignes écrites dans " + output.toAbsolutePath());
            merged.forEach(l -> System.out.println("  " + l));
        } // ExecutorService est AutoCloseable (Java 19+) : close() attend la fin des tâches
    }
}

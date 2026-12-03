package fr.aelion.java.multithreading.exo10;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;
import java.nio.file.Files;

/**
 * Exercice 10 : compare une lecture séquentielle, la stratégie A (blocs) et la stratégie B (producteur-consommateur).
 * Usage : Main [nbLignes] [coûtParLigneMs]
 *   - sans coût de traitement : le séquentiel gagne souvent (overhead des threads > gain)
 *   - avec un coût (ex. 2 ms/ligne) : les stratégies parallèles prennent nettement l'avantage
 * À lancer depuis la racine du module (06-multithreading).
 */
public class Main {
    public static void main(String[] args) throws Exception {
        int lines = args.length > 0 ? Integer.parseInt(args[0]) : FileGenerator.DEFAULT_LINES;
        LineFilter.workCostMs = args.length > 1 ? Long.parseLong(args[1]) : 0;

        Path input = FileGenerator.BIG_FILE;
        FileGenerator.generate(input, lines);
        System.out.printf("Fichier : %d lignes, coût simulé : %d ms/ligne%n", lines, LineFilter.workCostMs);

        time("Séquentiel (référence)", () -> {
            try (Stream<String> s = Files.lines(input)) {
                Files.write(Paths.get("output", "output_filtered_seq.txt"), s.filter(LineFilter::isEven).toList());
            }
        });
        time("Stratégie A - blocs", () ->
                new BlockStrategy(250).run(input, Paths.get("output", "output_filtered.txt")));
        time("Stratégie B - producteur/consommateur", () ->
                new ProducerConsumerStrategy(4).run(input, Paths.get("output", "output_filtered_b.txt")));
    }

    @FunctionalInterface
    interface Task {
        void run() throws Exception;
    }

    private static void time(String label, Task task) throws Exception {
        long start = System.nanoTime();
        task.run();
        System.out.printf("%-40s : %d ms%n", label, (System.nanoTime() - start) / 1_000_000);
    }
}

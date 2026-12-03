package fr.aelion.java.multithreading.exo10;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Génère bigfile.txt : "Unique file #1 line N" pour N de 1 à LINES. */
public class FileGenerator {
    public static final Path BIG_FILE = Paths.get("output", "bigfile.txt");
    public static final int DEFAULT_LINES = 1000;

    public static void main(String[] args) throws IOException {
        int lines = args.length > 0 ? Integer.parseInt(args[0]) : DEFAULT_LINES;
        generate(BIG_FILE, lines);
        System.out.println(lines + " lignes générées dans " + BIG_FILE.toAbsolutePath());
    }

    public static void generate(Path file, int lines) throws IOException {
        Files.createDirectories(file.getParent());
        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            for (int i = 1; i <= lines; i++) {
                writer.write("Unique file #1 line " + i);
                writer.newLine();
            }
        }
    }
}

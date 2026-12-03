package fr.aelion.java.multithreading.exo9;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Lit UN fichier et renvoie ses lignes dont le numéro de ligne est pair.
 * Callable (et non Runnable) : la tâche renvoie un résultat récupérable via un Future.
 */
public class FileReaderTask implements Callable<List<String>> {

    // dernier nombre de la ligne = numéro de ligne ("file #2 line 4" -> 4)
    private static final Pattern LAST_NUMBER = Pattern.compile("(\\d+)\\s*$");

    private final Path file;

    public FileReaderTask(Path file) {
        this.file = file;
    }

    @Override
    public List<String> call() throws IOException {
        System.out.println(Thread.currentThread().getName() + " lit " + file.getFileName());
        // try-with-resources : Files.lines garde le fichier ouvert tant que le stream n'est pas fermé
        try (Stream<String> lines = Files.lines(file)) {
            return lines.filter(FileReaderTask::hasEvenNumber).toList();
        }
    }

    static boolean hasEvenNumber(String line) {
        Matcher m = LAST_NUMBER.matcher(line);
        return m.find() && Integer.parseInt(m.group(1)) % 2 == 0;
    }
}

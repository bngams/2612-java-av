package fr.aelion.java.multithreading.exo10;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Traitement appliqué à chaque ligne : garder les lignes au numéro pair. */
public final class LineFilter {
    private static final Pattern LAST_NUMBER = Pattern.compile("(\\d+)\\s*$");

    /** Coût de calcul simulé par ligne (ms), pour voir l'intérêt du parallélisme. 0 = aucun. */
    public static long workCostMs = 0;

    private LineFilter() {
    }

    public static boolean isEven(String line) {
        simulateWork();
        Matcher m = LAST_NUMBER.matcher(line);
        return m.find() && Integer.parseInt(m.group(1)) % 2 == 0;
    }

    private static void simulateWork() {
        if (workCostMs > 0) {
            try {
                Thread.sleep(workCostMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

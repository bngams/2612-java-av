package fr.aelion.java.multithreading.exo5;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(4); // pool de 4 threads

        List<Future<String>> results = new ArrayList<>();

        for (int i = 1; i <= 8; i++) {
            Callable<String> task = new MyTask(i);
            Future<String> future = executor.submit(task);
            results.add(future);
        }

        for (Future<String> future : results) {
            try {
                System.out.println("Résultat reçu : " + future.get());
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }

        executor.shutdown();
        System.out.println("Toutes les tâches sont terminées.");
    }
}

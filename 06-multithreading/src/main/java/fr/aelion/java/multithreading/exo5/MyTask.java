package fr.aelion.java.multithreading.exo5;

import java.util.concurrent.Callable;

public class MyTask implements Callable<String> {
    private final int taskId;

    public MyTask(int taskId) {
        this.taskId = taskId;
    }

    @Override
    public String call() throws Exception {
        System.out.println("Tâche " + taskId + " démarrée par " + Thread.currentThread().getName());
        Thread.sleep(1000); // simulation d'un traitement
        return "Résultat de la tâche " + taskId;
    }
}

package fr.aelion.java.multithreading.exo4;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    private static final int INITIAL_BALANCE = 500;
    private static final int AMOUNT = 100;
    private static final int THREADS = 10;

    public static void main(String[] args) throws InterruptedException {
        // run("Sans synchronisation", new UnsafeBankAccount(INITIAL_BALANCE));
        // run("Avec synchronized", new SynchronizedBankAccount(INITIAL_BALANCE));
        // run("Avec AtomicInteger", new AtomicBankAccount(INITIAL_BALANCE));
    }

    private static void run(String label, BankAccount account) throws InterruptedException {
        AtomicInteger successes = new AtomicInteger();
        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= THREADS; i++) {
            Thread t = new Thread(() -> {
                if (account.withdraw(AMOUNT)) {
                    successes.incrementAndGet();
                }
            }, "Client-" + i);
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }

        System.out.printf("%-22s : %d retraits réussis de %d, solde final = %d%s%n",
                label, successes.get(), AMOUNT, account.getBalance(),
                account.getBalance() < 0 ? "  <-- SOLDE NÉGATIF !" : "");
    }
}

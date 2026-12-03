package fr.aelion.java.multithreading.exo4;

/**
 * Version NON thread-safe : "check-then-act" non atomique.
 * Deux threads peuvent passer le test (balance >= amount) avant que l'un d'eux ne débite
 * -> solde négatif (race condition).
 */
public class UnsafeBankAccount implements BankAccount {
    private int balance;

    public UnsafeBankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    @Override
    public boolean withdraw(int amount) {
        if (balance >= amount) {
            simulateLatency(); // élargit la fenêtre de concurrence
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public int getBalance() {
        return balance;
    }

    static void simulateLatency() {
        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

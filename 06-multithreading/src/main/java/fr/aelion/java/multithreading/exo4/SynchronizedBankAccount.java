package fr.aelion.java.multithreading.exo4;

/**
 * Correction 1 : synchronized rend le test + le débit atomiques
 * (un seul thread à la fois dans withdraw sur une même instance).
 */
public class SynchronizedBankAccount implements BankAccount {
    private int balance;

    public SynchronizedBankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    @Override
    public synchronized boolean withdraw(int amount) {
        if (balance >= amount) {
            UnsafeBankAccount.simulateLatency();
            balance -= amount;
            return true;
        }
        return false;
    }

    @Override
    public synchronized int getBalance() {
        return balance;
    }
}

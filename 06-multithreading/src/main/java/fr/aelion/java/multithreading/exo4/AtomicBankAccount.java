package fr.aelion.java.multithreading.exo4;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Correction 2 : AtomicInteger, sans verrou.
 * Attention : get() puis addAndGet(-amount) ne suffirait PAS (toujours check-then-act).
 * On utilise compareAndSet : le débit n'est appliqué que si le solde n'a pas changé
 * depuis la lecture, sinon on recommence.
 */
public class AtomicBankAccount implements BankAccount {
    private final AtomicInteger balance;

    public AtomicBankAccount(int initialBalance) {
        this.balance = new AtomicInteger(initialBalance);
    }

    @Override
    public boolean withdraw(int amount) {
        while (true) {
            int current = balance.get();
            if (current < amount) {
                return false;
            }
            UnsafeBankAccount.simulateLatency();
            if (balance.compareAndSet(current, current - amount)) {
                return true;
            }
            // un autre thread a modifié le solde entre-temps : on réessaie
        }
    }

    @Override
    public int getBalance() {
        return balance.get();
    }
}

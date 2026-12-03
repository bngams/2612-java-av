package fr.aelion.java.multithreading.exo4;

public interface BankAccount {
    /** Retire amount si le solde est suffisant. @return true si le retrait a eu lieu */
    boolean withdraw(int amount);

    int getBalance();
}

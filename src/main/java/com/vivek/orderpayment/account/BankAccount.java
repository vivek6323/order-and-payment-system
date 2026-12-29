package com.vivek.orderpayment.account;

/**
 * Priya's account. The account guards its own balance:
 * no outside code can set the balance directly.
 *
 * TODO (Topic 1): implement the guards so BankAccountTest passes.
 */
public class BankAccount {

    private long balance;

    public BankAccount(long openingBalance) {
        this.balance = openingBalance;
    }

    public void deposit(long amount) {
        // TODO: reject zero/negative amounts, then add to balance
        balance += amount;
    }

    public void withdraw(long amount) {
        // TODO: reject zero/negative amounts and amounts above the balance
        balance -= amount;
    }

    public long getBalance() {
        return balance;
    }
}

package com.vivek.orderpayment.account;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BankAccountTest {

    @Test
    void depositAddsToBalance() {
        BankAccount account = new BankAccount(1000);
        account.deposit(500);
        assertEquals(1500, account.getBalance());
    }

    @Test
    void withdrawSubtractsFromBalance() {
        BankAccount account = new BankAccount(1000);
        account.withdraw(400);
        assertEquals(600, account.getBalance());
    }

    @Test
    void negativeDepositIsRejected() {
        BankAccount account = new BankAccount(1000);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-100));
        assertEquals(1000, account.getBalance());
    }

    @Test
    void zeroDepositIsRejected() {
        BankAccount account = new BankAccount(1000);
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        assertEquals(1000, account.getBalance());
    }

    @Test
    void withdrawMoreThanBalanceIsRejected() {
        BankAccount account = new BankAccount(1000);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(2000));
        assertEquals(1000, account.getBalance());
    }

    @Test
    void negativeOpeningBalanceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(-1));
    }
}

package test;

import model.BankAccount;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankAccountProTest {

    @Test
    void testValidDeposit() {
        BankAccount acc = new BankAccount("Franck", 1000);
        acc.deposit(500);
        assertEquals(1500, acc.getBalance());
    }

    @Test
    void testDepositExceedsMaxBalance() {
        BankAccount acc = new BankAccount("Franck", 199000);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(2000));
    }

    @Test
    void testDepositNegative() {
        BankAccount acc = new BankAccount("Franck", 500);
        assertThrows(IllegalArgumentException.class, () -> acc.deposit(-10));
    }

    @Test
    void testValidWithdraw() {
        BankAccount acc = new BankAccount("Franck", 100);
        acc.withdraw(50); // 50 + 2.5 fee = 52.5
        assertEquals(47.5, acc.getBalance());
    }

    @Test
    void testWithdrawInsufficientBalanceBecauseOfFee() {
        BankAccount acc = new BankAccount("Franck", 50);
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(50));
    }

    @Test
    void testWithdrawNegative() {
        BankAccount acc = new BankAccount("Franck", 100);
        assertThrows(IllegalArgumentException.class, () -> acc.withdraw(-2));
    }

    @Test
    void testInvariantBalanceNeverNegative() {
        BankAccount acc = new BankAccount("Franck", 1000);
        assertTrue(acc.getBalance() >= 0);
    }
}


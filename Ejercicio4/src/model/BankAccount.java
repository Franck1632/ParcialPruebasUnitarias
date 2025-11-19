package model;


public class BankAccount {

    private String owner;
    private double balance;

    private static final double MAX_BALANCE = 200000.0;
    private static final double WITHDRAW_FEE = 2.5;

    public BankAccount(String owner, double balance) {
        if (balance < 0 || balance > MAX_BALANCE) {
            throw new IllegalArgumentException("Invalid initial balance");
        }
        this.owner = owner;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0 || (balance + amount) > MAX_BALANCE) {
            throw new IllegalArgumentException("Invalid deposit");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || (amount + WITHDRAW_FEE) > balance) {
            throw new IllegalArgumentException("Invalid withdraw");
        }
        balance -= (amount + WITHDRAW_FEE);
    }

    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }
}

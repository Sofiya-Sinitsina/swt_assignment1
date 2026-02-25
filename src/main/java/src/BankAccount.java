package src;

public class BankAccount {
    private int accountId;
    private String ownerName;
    private double balance;

    public BankAccount(int accountId, String ownerName, double balance) {
        this.accountId = accountId;
        this.ownerName = ownerName;
        if (balance < 0){
            throw new IllegalArgumentException("The balance should be positive");
        } else {
            this.balance = balance;
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount should be positive");
        } else {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount should be positive");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Amount cannot be greater than the balance");
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }
}

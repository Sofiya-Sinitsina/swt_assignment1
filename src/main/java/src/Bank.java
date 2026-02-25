package src;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    public static List<BankAccount> accounts = new ArrayList<>();
    public static double totalAsset;

    public static void addAccount(BankAccount account) {
        accounts.add(account);
    }

    public static double getTotalAssets() {
        for (BankAccount acc : accounts) {
            totalAsset += acc.getBalance();
        }
        return totalAsset;
    }

    public static void transfer(BankAccount from, BankAccount to, double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("The amount should be positive");
        }
        if (amount > from.getBalance()) {
            throw new IllegalArgumentException("The amount cannot be greater than a balance");
        }
        from.withdraw(amount);
        to.deposit(amount);
    }
}

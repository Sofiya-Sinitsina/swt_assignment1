package src;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    @Test
    public void constructor_validBalance_successfulInitialization() {
        BankAccount account = new BankAccount(1, "Name1", 100);
        assertEquals(100.0, account.getBalance(), () -> "Invalid input!");
    }

    @Test
    public void constructor_negativeBalance_throwException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BankAccount(1, "Name1", -5),
                () -> "Balance should be positive");
    }

    @Test
    public void deposit_normalIncrease_successfulBalanceUpdate() {
        BankAccount account = new BankAccount(1, "Name", 100);
        account.deposit(50);
        assertEquals(150.0, account.getBalance(),
                () -> "Wrong calculation!");
    }

    @Test
    public void deposit_zeroIncrease_throwException() {
        BankAccount account = new BankAccount(1, "Name", 100);
        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(0),
                () -> "Amount should be greater than 0");
    }

    @Test
    public void deposit_negativeIncrease_throwException() {
        BankAccount account = new BankAccount(1, "Name", 100);
        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(-15),
                () -> "Amount should be greater than 0");
    }

    @Test
    public void withdraw_normalValue_successfulBalanceUpdate() {
        BankAccount account = new BankAccount(1, "Name", 100);
        account.withdraw(20);
        assertEquals(80.0, account.getBalance(),
                () -> "Wrong calculation!");
    }

    @Test
    public void withdraw_equalValue_successfulBalanceUpdate() {
        BankAccount account = new BankAccount(1, "Name", 100);
        account.withdraw(100);
        assertEquals(0.0, account.getBalance(),
                () -> "Wrong calculation!");
    }

    @Test
    public void withdraw_exceedingValue_throwException() {
        BankAccount account = new BankAccount(1, "Name", 100);
        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(200),
                () -> "Amount should be less than balance");
    }

    @Test
    public void withdraw_negativeValue_throwException() {
        BankAccount account = new BankAccount(1, "Name", 100);
        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(-10),
                () -> "Amount should be positive");
    }
}
package src;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankTest {
    @Test
    public void addAccount_validValue_successfulAddition() {
        Bank.addAccount(new BankAccount(1, "Name1", 100));
        assertEquals(100.0, Bank.accounts.get(0).getBalance(),
                () -> "Invalid input");
    }

    @Test
    public void getTotalAssets_validValue_successfulCalc() {
        Bank.addAccount(new BankAccount(1, "Name1", 100));
        Bank.addAccount(new BankAccount(2, "Name2", 200));
        assertEquals(300.0, Bank.getTotalAssets(),
                () -> "Wrong calculation!");
    }

    @Test
    public void transfer_validValue_successBalanceUpdate() {
        BankAccount from = new BankAccount(1, "F", 200);
        BankAccount to = new BankAccount(2, "T", 100);
        Bank.transfer(from, to, 50);
        assertAll("Wrong calculations",
                () -> assertEquals(150.0, from.getBalance(),
                        () -> "Wrong calculations"),
                () -> assertEquals(150.0, to.getBalance(),
                        () -> "Wrong calculations"));
    }

    @Test
    public void transfer_insufficientValue_throwException() {
        BankAccount from = new BankAccount(1, "F", 200);
        BankAccount to = new BankAccount(2, "T", 100);
        assertThrows(IllegalArgumentException.class,
                () -> Bank.transfer(from, to, 350),
                () -> "Out of the balance!");
    }

    @Test
    public void transfer_equalValue_noUpdate() {
        BankAccount from = new BankAccount(1, "F", 200);
        BankAccount to = new BankAccount(2, "T", 100);
        assertAll("Wrong calculations",
                () -> assertThrows(IllegalArgumentException.class,
                        () -> Bank.transfer(from, to, 0.0),
                        () -> "Amount cannot be negative"),
                () -> assertEquals(200.0, from.getBalance(),
                        () -> "Wrong calculations"),
                () -> assertEquals(100.0, to.getBalance(),
                        () -> "Wrong calculations"));
    }
}
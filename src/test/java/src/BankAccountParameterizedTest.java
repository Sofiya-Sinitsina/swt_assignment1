package src;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountParameterizedTest {
    private static BankAccount account;

    @BeforeEach
    public void setUp() {
        account = new BankAccount(1, "N", 100.0);
    }

    @ParameterizedTest
    @CsvSource({
            //normal values
            "50.0, 150.0",
            "100.0, 200.0",
            "250.75, 350.75",
            "14.79, 114.79",
            //boundary values
            "0.01, 100.01",
            "100.0, 200.0",
            "99.99, 199.99"
    })
    public void deposit_validValues_successfulBalanceUpdate(double amount, double expectedBalance) {
        account.deposit(amount);
        assertEquals(expectedBalance, account.getBalance(), 0.001,
                () -> "Wrong calculation!");
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.5, -578})
    public void deposit_edgeValues_throwsException(double amount) {
        assertThrows(IllegalArgumentException.class,
                () -> account.deposit(amount),
                () -> "Amount should be positive");
    }

    @ParameterizedTest
    @CsvSource({
            //normal values
            "50.0, 50.0",
            "14.79, 85.21",
            //boundary values
            "0.01, 99.99",
            "100.0, 0.0",
            "99.99, 0.01"
    })
    public void withdraw_validValues_successfulBalanceUpdate(double amount, double expectedBalance) {
        account.withdraw(amount);
        assertEquals(expectedBalance, account.getBalance(), 0.001,
                () -> "Wrong calculation!");
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, -1.0, -100.5, -578})
    public void withdraw_edgeValues_throwsException(double amount) {
        assertThrows(IllegalArgumentException.class,
                () -> account.withdraw(amount),
                () -> "Amount should be positive");
    }
}
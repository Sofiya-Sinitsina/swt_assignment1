package src;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class BankParameterizedTest {
    private static BankAccount from;
    private static BankAccount to;

    @BeforeEach
    public void setUp() {
        from = new BankAccount(1, "f", 500.0);
        to = new BankAccount(2, "t", 100.0);
    }

    @ParameterizedTest
    @CsvSource({
            //normal values
            "100.0, 400.0, 200.0",
            "50.12, 449.88, 150.12",
            "14.7, 485.3, 114.7",
            //boundary values
            "0.01, 499.99, 100.01",
            "500.0, 0.0, 600.0"
    })
    public void transfer_validValues_successfulBalanceUpdate(double amount, double expectedFromBalance, double expectedToBalance) {
        Bank.transfer(from, to, amount);
        assertAll("Wrong calculations",
                () -> assertEquals(expectedFromBalance, from.getBalance(),
                        () -> "Wrong calculations"),
                () -> assertEquals(expectedToBalance, to.getBalance(),
                        () -> "Wrong calculations"));
    }

    @ParameterizedTest
    @ValueSource(doubles = {500.1, 500.001, -50.0, -46.7})
    public void transfer_edgeValues_throwException(double amount) {
        assertThrows(IllegalArgumentException.class,
                () -> Bank.transfer(from, to, amount),
                () -> "Wrong logic!");
    }
}
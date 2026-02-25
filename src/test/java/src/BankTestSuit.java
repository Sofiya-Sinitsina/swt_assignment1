package src;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({BankTest.class, BankAccountTest.class, BankAccountParameterizedTest.class, BankParameterizedTest.class})
class BankTestSuit {

}
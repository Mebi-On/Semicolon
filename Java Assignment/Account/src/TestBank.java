import Exceptions.AccountNotFoundException;
import Exceptions.InvalidAmountException;
import Exceptions.InvalidPinException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BankTest {
    private Bank bank;
    private Account account1;
    private Account account2;

    @BeforeEach
    void setUp() {
        bank = new Bank("BigBank");
        bank.registerCustomer("John", "Doe", "1234");
        bank.registerCustomer("Jane", "Smith", "5678");
    }

    @Test
    void testDepositIntoExistingAccount() {
        bank.deposit(123456780, BigDecimal.valueOf(1000), "1234"); //Change the account number from Acount newAccount = bank.register() newAccount.getAccountNumber()
        assertEquals(BigDecimal.valueOf(1000), bank.checkBalance(123456780, "1234"));
    }

    @Test
    void testDepositIntoNoneExistingAccount() {
        assertThrows(AccountNotFoundException.class, () ->{
            bank.deposit(123456781, BigDecimal.valueOf(1000), "1234");
        });
    }

    @Test
    void testDepositZeroIntoAccount() {
        bank.deposit(123456780, BigDecimal.ZERO, "1234");
        assertEquals(BigDecimal.ZERO, bank.checkBalance(123456780, "1234"));
    }

    @Test
    void testDepositNegativeAmount() {
        assertThrows(InvalidAmountException.class, () -> {
            bank.deposit(123456780, BigDecimal.valueOf(-1000), "1234");
        });
    }


    @Test
    void testWithdrawFromExistingAccount() {
        bank.deposit(123456780, BigDecimal.valueOf(1000), "1234");
        bank.withdraw(123456780, BigDecimal.valueOf(500),"1234");
        assertEquals(BigDecimal.valueOf(500), bank.checkBalance(123456780, "1234"));
    }

    @Test
    void testWithdrawFromNoneExistingAccount() {
        bank.deposit(123456780, BigDecimal.valueOf(1000), "1234");
        assertThrows(AccountNotFoundException.class, () ->{
            bank.withdraw(123456781, BigDecimal.valueOf(500),"1234");
        });
    }

    @Test
    void testWithdrawZeroFromAccount() {
        bank.deposit(123456780, BigDecimal.valueOf(1000), "1234");
        bank.withdraw(123456780, BigDecimal.ZERO,"1234");
        assertEquals(BigDecimal.valueOf(1000), bank.checkBalance(123456780, "1234"));
    }

    @Test
    void testWithdrawNegativeAmount() {
        assertThrows(InvalidAmountException.class, () -> {
            bank.deposit(123456780, BigDecimal.valueOf(1000), "1234");
            bank.withdraw(123456780, BigDecimal.valueOf(-500),"1234");

        });
    }

    @Test
    void testTransfaerBetweenExistingAccounts() {
        bank.deposit(123456780, BigDecimal.valueOf(1000), "1234");

        bank.transfer(123456780, 987654321, 500, "1234");

        assertEquals(BigDecimal.valueOf(500), bank.checkBalance(123456780, "1234"));
        assertEquals(BigDecimal.valueOf(500), bank.checkBalance(987654321, "5678"));
    }

    @Test
    void testTransferFromNonExistingAccount() {
        assertThrows(AccountNotFoundException.class, () -> {
            bank.transfer(1111111111, 987654321, 500, "1234");
        });
    }

    @Test
    void testTransferToNonExistingAccount() {
        bank.deposit(123456780, BigDecimal.valueOf(1000), "1234");

        assertThrows(AccountNotFoundException.class, () -> {
            bank.transfer(123456780, 1111111111, 500, "1234");
        });
    }

    @Test
    void testRemoveExistingAccount() {
        bank.removeAccount(123456780, "1234");

        assertThrows(AccountNotFoundException.class, () -> {
            bank.deposit(123456780, BigDecimal.ZERO, "1234");
        });
    }

    @Test
    void testRemoveAccountWithWrongPin() {
        assertThrows(InvalidPinException.class, () -> {
            bank.removeAccount(123456780, "1112");
        });
    }

    @Test
    void testRemoveNonExistingAccount() {
        assertThrows(AccountNotFoundException.class, () -> {
            bank.removeAccount(1111111111, "1234");
        });
    }



}
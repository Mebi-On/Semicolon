import Exceptions.InvalidAmountException;
import Exceptions.InvalidPinException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;


class TestAccount {
    private Account account;


    @BeforeEach
    void setUp() {
        account = new Account("John Doe", "12345678910", "1111");
    }

    @Test
    void testDepositIntoAccountWith0Balance() {
        account.deposit("1111", BigDecimal.valueOf(200));
        assertEquals(BigDecimal.valueOf(200), account.getBalance("1111"));
    }

    @Test
    void testDeposit0IntoAccountWith0Balance() {
        account.deposit("1111", BigDecimal.valueOf(0));
        assertEquals(BigDecimal.valueOf(0), account.getBalance("1111"));
    }

    @Test
    void testDepositNegativeIntoAccountWith0Balance() {
        assertThrows(InvalidAmountException.class, () -> {
            account.deposit("1111", BigDecimal.valueOf(-200));
        })
    ;}

    @Test
    void testWithdrawFromAccountWith300Balance() {
        account.deposit("1111", BigDecimal.valueOf(300));
        account.withdraw("1111", BigDecimal.valueOf(200));
        assertEquals(BigDecimal.valueOf(100), account.getBalance("1111"));
    }

    @Test
    void testWithdraw0FromAccountWith100Balance() {
        account.deposit("1111", BigDecimal.valueOf(100));
        account.withdraw("1111", BigDecimal.valueOf(0));
        assertEquals(BigDecimal.valueOf(100), account.getBalance("1111"));
    }

    @Test
    void testWithdrawNegativeAmountFromAccountWith100Balance() {
        assertThrows(InvalidAmountException.class, () -> {
            account.withdraw("1111", BigDecimal.valueOf(-200));
        });
    }

    @Test
    void testWithdrawAmountFGreaterThanBalance() {
        account.deposit("1111", BigDecimal.valueOf(200));
        assertThrows(InvalidAmountException.class, () -> {
            account.withdraw("1111", BigDecimal.valueOf(300));
        });
    }

    @Test
    void testCheckBalance() {
        account.deposit("1111", BigDecimal.valueOf(3000));
        assertEquals(BigDecimal.valueOf(3000), account.getBalance("1111"));
    }

    @Test
    void testUpdatePin() {
        account.updatePin("1234", "1111");
        assertEquals(account.getPin(), "1234");
    }

    @Test
    void testUpdatePinWithIncorectOldPin() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.updatePin("1234", "1112");
        });
    }


    @Test
    void testUpdatePinWithPinOfLength5() {
        assertThrows(InvalidPinException.class, () -> {
            account.updatePin("111111", "1111");
        });
    }
}


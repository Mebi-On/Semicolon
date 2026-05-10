import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class TestAccountNumberGenerator {


    @Test
    void testGenerator() {
       String actual = AccountNumberGenerator.generateAccountNumber();
       System.out.println(actual);
       assertEquals(actual.length(), 13);
    }
}


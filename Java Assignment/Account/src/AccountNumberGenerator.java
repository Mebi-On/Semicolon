import java.util.concurrent.ThreadLocalRandom;

    public class AccountNumberGenerator {

        private static final int accountNumberLength = 13;
        private static String accountNumber = ""; // 10^12

        private static final BankAccountCode[] BankCode = BankAccountCode.values();

        public static int checkDigit(String accountNumber) {
            int sum = 0;
            for (int index = 0; index < accountNumber.length(); index++) {
                char character = accountNumber.charAt(index);
                int digit = character - '0';

                if (index == 1 || index == 4 || index == 7 || index == 10) sum += digit * 7;
                else sum += digit * 3;
            }

            int checkDigit = sum % 10;

            if (checkDigit != 0) {
                checkDigit = 10 - checkDigit;
            }
            return checkDigit;
        }

        public static String generateAccountNumber() {
            BankAccountCode randomBank = BankCode[ThreadLocalRandom.current().nextInt(BankCode.length)];

            while (accountNumber.length() < 12) {
                long suffixValue = ThreadLocalRandom.current().nextLong(100_000_000L, 1_000_000_000L);

                accountNumber = randomBank.getBankCode() + String.valueOf(suffixValue);
                System.out.println(accountNumber);
            }

            System.out.println(checkDigit(accountNumber));
            System.out.println();
            return accountNumber + checkDigit(accountNumber);
        }

    }
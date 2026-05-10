import Exceptions.AccountNotFoundException;
import Exceptions.InvalidPinException;

import java.math.BigDecimal;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private final String name;
    private final List<Account> accounts;

    public Bank(String name) {
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public String getName(){
        return this.name;
    }

    public void registerCustomer(String firstName, String secondName, String pin) {
        String name = firstName + " " + secondName;
        Account newAccount = new Account(name, AccountNumberGenerator.generateAccountNumber(), "1234");
        //add generate account number methold that generates a 8 digit number unique to each account
        accounts.add(newAccount);
    }

    public Account findAccount(int accountNumber) {
        for (Account account : accounts) if (account.getNumber().equals(accountNumber)) return account;
        throw new AccountNotFoundException("Account not found, Invalid account number");
    }

    public void deposit(int accountNumber, BigDecimal amount, String pin) {
        Account account = findAccount(accountNumber);
        account.deposit(pin, amount);
    }

    public void withdraw(int accountNumber, BigDecimal amount, String pin) {
        Account account = findAccount(accountNumber);
        account.withdraw(pin, amount);
    }

    public void transfer(int sender, int reciver, int amount, String pin) {// rename pin and to account and from account to sender and reciver
        Account fromAccount = findAccount(sender);
        Account toAccount = findAccount(reciver);

        fromAccount.withdraw(pin, BigDecimal.valueOf(amount));
        toAccount.deposit(toAccount.getPin(), BigDecimal.valueOf(amount));
    }

    public void displayAllAccounts() {
        for (Account account : accounts) System.out.println(account);
    }

    public BigDecimal checkBalance(int accountNumber, String pin) {
        Account account = findAccount(accountNumber);
        if (account.getPin().equals(pin)) return account.getBalance(pin);
        return null;
    }

    public void removeAccount(int accountNumber, String pin) {
        Account account = findAccount(accountNumber);
        if ( !account.getPin().equals(pin)) throw new InvalidPinException("Invalid Pin");
            else accounts.remove(account);

    }



}



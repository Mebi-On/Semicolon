import Exceptions.InvalidAmountException;
import Exceptions.InvalidPinException;

import java.math.BigDecimal;

public class Account {
    private final String name; // Change to first name and last name
    private String pin;
    private BigDecimal balance;
    private final String number; // Chane to int

    public Account(String name, String number, String pin){
        this.name = name;
        this.number = number;
        this.balance = BigDecimal.ZERO;
        this.pin = pin;
    }

    public BigDecimal getBalance(String pinNumber){
        if (!pinNumber.equals(this.pin)) throw new InvalidPinException("Invalid pin number");
        return this.balance;
    }

    public void deposit(String pinNumber, BigDecimal amount){
        if (!pinNumber.equals(this.pin)) throw new InvalidPinException("Invalid pin number");
        if (amount.compareTo(BigDecimal.ZERO) < 0) throw new InvalidAmountException("Amount cannot be negative");

        this.balance = this.balance.add(amount);
    }

    public void withdraw(String pinNumber, BigDecimal amount) {
        if (!pinNumber.equals(this.pin)) throw new InvalidPinException("Invalid pin number");
        if (amount.compareTo(BigDecimal.ZERO) < 0) throw new InvalidAmountException("Amount cannot be negative");
        if (amount.compareTo(balance) > 0) throw new InvalidAmountException("Amount cannot be more than balance");

        this.balance = balance.subtract(amount);
    }

    public void updatePin(String newPin, String oldPin){
        if (!oldPin.equals(getPin())) throw new InvalidPinException("Incorrect Pin");
        if (newPin.length() != 4) throw new InvalidPinException("Pin must be 4 digits");

        this.pin = newPin;
    }

    public String getPin( ){
        return this.pin;
    }

    public String getNumber() {
        return this.number;
    }

    public boolean isValidPin(String pin){
        if (!this.pin.equals(pin)) throw new InvalidPinException("Incorrect Pin entered.");
        return true;
    }

    //To String Override
    @Override
    public String toString(){
        return ("Account{" + "\naccountNumber: " + number + "\nname: " + name);
    }
}

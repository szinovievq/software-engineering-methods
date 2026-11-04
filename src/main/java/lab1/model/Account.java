package lab1.model;

import lab1.exception.PaymentException;

import java.math.BigDecimal;

public class Account {

    private final String number;
    private BigDecimal balance;
    private AccountStatus status = AccountStatus.ACTIVE;

    public Account(String number, BigDecimal balance) {
        this.number = number;
        this.balance = balance;
    }

    public void deposit(BigDecimal amount) {
        requireActive();
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        requireActive();
        if (balance.compareTo(amount) < 0) {
            throw new PaymentException("Недостаточно средств на счете " + number);
        }
        balance = balance.subtract(amount);
    }

    public void close() {
        status = AccountStatus.CLOSED;
    }

    private void requireActive() {
        if (status != AccountStatus.ACTIVE) {
            throw new PaymentException("Счет " + number + " аннулирован");
        }
    }

    public String getNumber() {
        return number;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public AccountStatus getStatus() {
        return status;
    }
}

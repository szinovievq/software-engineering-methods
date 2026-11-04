package lab1.model;

import lab1.exception.PaymentException;

import java.math.BigDecimal;

public class CreditCard {

    private final String number;
    private final BigDecimal creditLimit;
    private BigDecimal debt = BigDecimal.ZERO;
    private CardStatus status = CardStatus.ACTIVE;

    public CreditCard(String number, BigDecimal creditLimit) {
        this.number = number;
        this.creditLimit = creditLimit;
    }

    /** Оплата в кредит*/
    public void charge(BigDecimal amount) {
        if (status != CardStatus.ACTIVE) {
            throw new PaymentException("Карта " + number + " заблокирована");
        }
        debt = debt.add(amount);
    }

    public void block() {
        status = CardStatus.BLOCKED;
    }

    public String getNumber() {
        return number;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    public BigDecimal getDebt() {
        return debt;
    }

    public CardStatus getStatus() {
        return status;
    }
}


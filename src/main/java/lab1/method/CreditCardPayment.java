package lab1.method;

import lab1.model.CreditCard;

import java.math.BigDecimal;

public class CreditCardPayment implements PaymentMethod {

    private final CreditCard card;

    public CreditCardPayment(CreditCard card) {
        this.card = card;
    }

    @Override
    public void pay(BigDecimal amount) {
        card.charge(amount);
    }
}

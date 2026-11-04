package lab1.model;

import java.math.BigDecimal;

public class Order {
    private final String id;
    private final BigDecimal amount;
    private boolean paid;

    public Order(String id, BigDecimal amount) {
        this.id = id;
        this.amount = amount;
    }

    public void markPaid() {
        paid = true;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return paid;
    }
}
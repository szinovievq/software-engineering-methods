package lab1.method;

import lab1.model.Account;

import java.math.BigDecimal;

public class AccountPayment implements PaymentMethod {

    private final Account account;

    public AccountPayment(Account account){
        this.account = account;
    }

    @Override
    public void pay(BigDecimal amount) {
        account.withdraw(amount);
    }
}

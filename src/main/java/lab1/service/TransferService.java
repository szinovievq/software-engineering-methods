package lab1.service;

import lab1.exception.PaymentException;
import lab1.model.Account;

import java.math.BigDecimal;

public class TransferService {

    public void transfer(Account from, Account to, BigDecimal amount) {

        from.withdraw(amount);

        try {
            to.deposit(amount);
        } catch (PaymentException e) {
            from.deposit(amount);
            throw e;
        }

    }

}

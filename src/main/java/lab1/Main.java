package lab1;

import lab1.exception.PaymentException;
import lab1.method.AccountPayment;
import lab1.method.CreditCardPayment;
import lab1.model.*;
import lab1.policy.CreditLimitExceededPolicy;
import lab1.service.*;

import java.math.BigDecimal;
import java.util.Collections;

public class Main {

    public static void main(String[] args) {
        Client ivan = new Client("Иванов Иван");
        Client petr = new Client("Петров Петр");
        Administrator admin = new Administrator("Анна");

        Account ivanAccount = new Account("4234-101", bg("10000"));
        Account petrAccount = new Account("4234-102", bg("550"));

        CreditCard card = new CreditCard("5555-0001", bg("5000"));

        ivan.addAccount(ivanAccount);
        ivan.addCard(card);
        petr.addAccount(petrAccount);

        OrderPaymentService orders = new OrderPaymentService();
        TransferService transfers = new TransferService();
        AccountService accounts = new AccountService();
        CardService cards = new CardService();
        CreditControlService control = new CreditControlService(
                Collections.singletonList(new CreditLimitExceededPolicy()), cards);

        section("1. Клиент оплачивает заказ со счета");
        Order order1 = new Order("O-1", bg("3000"));
        System.out.println(String.format("Заказ оплачен: %b    Баланс счета: %s    Счет: %s", order1.isPaid(), ivanAccount.getBalance(), ivanAccount.getNumber()));
        orders.payOrder(order1, new AccountPayment(ivanAccount));
        System.out.println(String.format("Заказ оплачен: %b    Баланс счета: %s    Счет: %s", order1.isPaid(), ivanAccount.getBalance(), ivanAccount.getNumber()));

        section("2. Клиент оплачивает заказ кредитной картой");
        Order order2 = new Order("O-2", bg("2000"));
        System.out.println(String.format("Заказ оплачен: %b    Долг: %s    Номер: %s", order2.isPaid(), card.getDebt(), card.getNumber()));
        orders.payOrder(order2, new CreditCardPayment(card));
        System.out.println(String.format("Заказ оплачен: %b    Долг: %s    Номер: %s", order2.isPaid(), card.getDebt(), card.getNumber()));

        section("3. Клиент делает платеж на другой счет");
        System.out.println(String.format("Баланс Ивана: %s  Баланс Петра: %s", ivanAccount.getBalance(), petrAccount.getBalance()));
        transfers.transfer(ivanAccount, petrAccount, bg("1000"));
        System.out.println(String.format("Баланс Ивана: %s  Баланс Петра: %s", ivanAccount.getBalance(), petrAccount.getBalance()));

        section("4. Долг по карте превысил кредитный лимит");
        orders.payOrder(new Order("O-3", bg("4000")), new CreditCardPayment(card));
        System.out.println(String.format("Долг: %s  Лимит: %s   Статус карты: %b", card.getDebt(), card.getCreditLimit(), card.getStatus()));
        boolean blocked = control.inspect(admin, card);
        System.out.println("Администратор " + admin.getName() + " заблокировал карту: " + blocked
                + ", статус: " + card.getStatus());

        section("5. Оплата заблокированной картой");
        attempt(() -> orders.payOrder(new Order("O-4", bg("500")), new CreditCardPayment(card)));

        section("6. Клиент сам блокирует карту");
        CreditCard card2 = new CreditCard("55555-0002", bg("500"));
        ivan.addCard(card2);
        System.out.println(String.format("Карта: %s Статус: %s", card2.getNumber(), card2.getStatus()));
        cards.block(card2);
        System.out.println(String.format("Карта: %s Статус: %s", card2.getNumber(), card2.getStatus()));

        section("7. Клиент аннулирует счет");
        System.out.println("Статус счета: " + ivanAccount.getStatus());
        accounts.cancel(ivanAccount);
        System.out.println("Статус счета: " + ivanAccount.getStatus());
        attempt(() -> orders.payOrder(new Order("O-5", bg("100")), new AccountPayment(ivanAccount)));
    }

    private static BigDecimal bg(String value){
        return new BigDecimal(value);
    }

    private static void section(String title) {
        System.out.println(String.format("\n========= %s =========", title));
    }

    private static void attempt(Runnable action){
        try {
            action.run();
        } catch (PaymentException e){
            System.out.println(e.getMessage());
        }
    }

}

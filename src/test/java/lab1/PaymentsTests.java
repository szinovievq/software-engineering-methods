package lab1;

import lab1.exception.PaymentException;
import lab1.method.AccountPayment;
import lab1.method.CreditCardPayment;
import lab1.method.PaymentMethod;
import lab1.model.*;
import lab1.policy.BlockPolicy;
import lab1.policy.CreditLimitExceededPolicy;
import lab1.service.*;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Arrays;

public class PaymentsTests {

    private static int passed = 0;
    private static int failed = 0;

    @Test
    public void payOrderFromAccount() {
        Account account = new Account("A-1", bd("10000"));
        Order order = new Order("O-1", bd("3000"));
        new OrderPaymentService().payOrder(order, new AccountPayment(account));
        check("Оплата со счета уменьшает баланс", eq(account.getBalance(), "7000"));
        check("Оплата со счета помечает заказ оплаченным", order.isPaid());
    }

    @Test
    public void payOrderInsufficientFunds() {
        Account account = new Account("A-1", bd("100"));
        Order order = new Order("O-1", bd("3000"));
        expectError("Нехватка средств: операция отклонена",
                () -> new OrderPaymentService().payOrder(order, new AccountPayment(account)));
        check("Нехватка средств: баланс не изменился", eq(account.getBalance(), "100"));
        check("Нехватка средств: заказ не оплачен", !order.isPaid());
    }

    @Test
    public void payOrderByCreditCard() {
        CreditCard card = new CreditCard("C-1", bd("5000"));
        Order order = new Order("O-1", bd("2000"));
        new OrderPaymentService().payOrder(order, new CreditCardPayment(card));
        check("Оплата картой увеличивает долг", eq(card.getDebt(), "2000"));
        check("Оплата картой помечает заказ оплаченным", order.isPaid());
    }

    //OCP: новый способ оплаты добавлен без изменения OrderPaymentService
    @Test
    public void newPaymentMethodWithoutChangingService() {
        int[] bonusPoints = {5000};
        PaymentMethod bonuses = amount -> bonusPoints[0] -= amount.intValue();
        Order order = new Order("O-1", bd("1200"));
        new OrderPaymentService().payOrder(order, bonuses);
        check("OCP: новый способ оплаты работает с тем же сервисом",
                order.isPaid() && bonusPoints[0] == 3800);
    }

    @Test
    public void transfer() {
        Account from = new Account("A-1", bd("1000"));
        Account to = new Account("A-2", bd("0"));
        new TransferService().transfer(from, to, bd("400"));
        check("Платеж: списание со счета отправителя", eq(from.getBalance(), "600"));
        check("Платеж: зачисление на счет получателя", eq(to.getBalance(), "400"));
    }

    @Test
    public void transferToClosedAccountIsRolledBack() {
        Account from = new Account("A-1", bd("1000"));
        Account to = new Account("A-2", bd("0"));
        to.close();
        expectError("Платеж на аннулированный счет отклоняется",
                () -> new TransferService().transfer(from, to, bd("400")));
        check("Платеж на аннулированный счет: списание откатилось", eq(from.getBalance(), "1000"));
    }

    @Test
    public void clientBlocksCard() {
        CreditCard card = new CreditCard("C-1", bd("5000"));
        new CardService().block(card);
        check("Клиент блокирует карту", card.getStatus() == CardStatus.BLOCKED);
        Order order = new Order("O-1", bd("100"));
        expectError("Оплата заблокированной картой отклоняется",
                () -> new OrderPaymentService().payOrder(order, new CreditCardPayment(card)));
    }

    @Test
    public void cancelAccount() {
        Account account = new Account("A-1", bd("250"));
        new AccountService().cancel(account);
        check("Аннулирование: статус CLOSED", account.getStatus() == AccountStatus.CLOSED);
        expectError("Операции по аннулированному счету запрещены", () -> account.deposit(bd("10")));
    }

    @Test
    public void adminBlocksCardOverLimit() {
        CreditCard card = new CreditCard("C-1", bd("1000"));
        card.charge(bd("1100")); // долг 1100 > лимит 1000
        check("Администратор блокирует карту при превышении лимита", control(new CreditLimitExceededPolicy()).inspect(admin(), card));
        check("Карта получила статус BLOCKED", card.getStatus() == CardStatus.BLOCKED);
    }

    @Test
    public void adminDoesNotBlockCardWithinLimit() {
        CreditCard card = new CreditCard("C-1", bd("1000"));
        card.charge(bd("900"));
        check("Карта в пределах лимита не блокируется", !control(new CreditLimitExceededPolicy()).inspect(admin(), card));
        check("Карта в пределах лимита остается ACTIVE", card.getStatus() == CardStatus.ACTIVE);
    }

    //OCP: новое правило блокировки добавлено без изменения CreditControlService
    @Test
    public void newBlockPolicyWithoutChangingService() {
        BlockPolicy debtOverFiveHundred = card -> card.getDebt().compareTo(bd("500")) > 0;
        CreditCard card = new CreditCard("C-1", bd("1000"));
        card.charge(bd("600"));
        check("OCP: новое правило блокировки сработало",
                control(new CreditLimitExceededPolicy(), debtOverFiveHundred).inspect(admin(), card));
    }

    private static CreditControlService control(BlockPolicy... policies) {
        return new CreditControlService(Arrays.asList(policies), new CardService());
    }

    private static Administrator admin() {
        return new Administrator("Тестовый администратор");
    }

    private static BigDecimal bd(String value) {
        return new BigDecimal(value);
    }

    private static boolean eq(BigDecimal actual, String expected) {
        return actual.compareTo(new BigDecimal(expected)) == 0;
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println(String.format("[OK]  [%d / %d]   %s", passed, failed, name));
        } else {
            failed++;
            System.out.println(String.format("[FAIL]  [%d / %d]   %s", passed, failed, name));
        }
    }

    private static void expectError(String name, Runnable action) {
        try {
            action.run();
            check(name, false);
        } catch (PaymentException e) {
            check(name, true);
        }
    }
}

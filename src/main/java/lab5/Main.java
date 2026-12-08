package lab5;

import java.util.Locale;
import java.util.stream.DoubleStream;

public final class Main {
    private static final String PIN = "1234";
    private static final String WAITING = "Ожидание";
    private static final String AUTHENTICATION = "Аутентификация пользователя";
    private static final String OPERATIONS = "Выполнение операций";
    private static final String BLOCKED = "Заблокирован";

    public static void main(String[] args) {
        Atm atm = new Atm("ATM-008", 1000, 0, PIN);
        System.out.printf(Locale.ROOT, "%s | %s | %d руб.%n", atm.id(), atm.stateName(), atm.cash());
        check(atm, "Выдача до ввода PIN", atm.withdraw(100), Result.UNAVAILABLE, WAITING, 1000);
        check(atm, "Неверный PIN", atm.enterPin("0000"), Result.WRONG_PIN, AUTHENTICATION, 1000);
        check(atm, "Отмена аутентификации", atm.finish(), Result.SESSION_ENDED, WAITING, 1000);
        check(atm, "Верный PIN", atm.enterPin(PIN), Result.AUTHENTICATED, OPERATIONS, 1000);
        check(atm, "Выдача сверх остатка", atm.withdraw(1100), Result.INSUFFICIENT_CASH, OPERATIONS, 1000);
        check(atm, "Нулевая выдача", atm.withdraw(0), Result.INVALID_AMOUNT, OPERATIONS, 1000);
        check(atm, "Частичная выдача", atm.withdraw(400), Result.CASH_DISPENSED, OPERATIONS, 600);
        check(atm, "Завершение сеанса", atm.finish(), Result.SESSION_ENDED, WAITING, 600);
        check(atm, "Новый сеанс", atm.enterPin(PIN), Result.AUTHENTICATED, OPERATIONS, 600);
        check(atm, "Выдача всего остатка", atm.withdraw(600), Result.CASH_DISPENSED, BLOCKED, 0);
        check(atm, "PIN после блокировки", atm.enterPin(PIN), Result.UNAVAILABLE, BLOCKED, 0);
        check(atm, "Отрицательная загрузка", atm.loadCash(-100), Result.INVALID_AMOUNT, BLOCKED, 0);
        check(atm, "Загрузка после блокировки", atm.loadCash(2000), Result.CASH_LOADED, WAITING, 2000);
        check(atm, "PIN после загрузки", atm.enterPin(PIN), Result.AUTHENTICATED, OPERATIONS, 2000);
        check(atm, "Загрузка во время сеанса", atm.loadCash(100), Result.CASH_LOADED, OPERATIONS, 2100);
        demonstrateConnectionFailure();
        demonstrateEmptyAtm();
        System.out.println("Все проверки пройдены.");
    }

    private static void demonstrateConnectionFailure() {
        var samples = DoubleStream.of(0.25, 0.75, 0.25, 0.75).iterator();
        Atm atm = new Atm("ATM-NET", 500, 0.5, PIN, samples::nextDouble);
        check(atm, "Сбой при проверке PIN", atm.enterPin(PIN), Result.NO_CONNECTION, AUTHENTICATION, 500);
        check(atm, "Повторный ввод PIN", atm.enterPin(PIN), Result.AUTHENTICATED, OPERATIONS, 500);
        check(atm, "Сбой при выдаче", atm.withdraw(200), Result.NO_CONNECTION, OPERATIONS, 500);
        check(atm, "Повторная выдача", atm.withdraw(200), Result.CASH_DISPENSED, OPERATIONS, 300);
    }

    private static void demonstrateEmptyAtm() {
        Atm atm = new Atm("ATM-EMPTY", 0, 0, PIN);
        check(atm, "Пустой банкомат при запуске", atm.withdraw(1), Result.UNAVAILABLE, BLOCKED, 0);
        check(atm, "Загрузка пустого банкомата", atm.loadCash(1), Result.CASH_LOADED, WAITING, 1);
        check(atm, "Слишком большая загрузка", atm.loadCash(Long.MAX_VALUE), Result.INVALID_AMOUNT, WAITING, 1);
    }

    private static void check(Atm atm, String operation, Result actual, Result expected, String state, long cash) {
        if (actual != expected || !state.equals(atm.stateName()) || cash != atm.cash()) {
            throw new AssertionError(operation + " — получено: " + actual + ", " + atm.stateName() + ", " + atm.cash());
        }
        System.out.printf(Locale.ROOT, "%s -> %s | %s | %d руб.%n", operation, actual, atm.stateName(), atm.cash());
    }
}

package lab5;

public enum Result {
    AUTHENTICATED("PIN принят"),
    WRONG_PIN("Неверный PIN"),
    NO_CONNECTION("Нет связи с банком"),
    CASH_DISPENSED("Деньги выданы"),
    INSUFFICIENT_CASH("В банкомате недостаточно денег"),
    INVALID_AMOUNT("Недопустимая сумма"),
    SESSION_ENDED("Сеанс завершен"),
    CASH_LOADED("Деньги загружены"),
    UNAVAILABLE("Операция недоступна в текущем состоянии");

    private final String message;

    Result(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return message;
    }
}

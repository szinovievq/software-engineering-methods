package lab5;

import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.DoubleSupplier;

public final class Atm {
    private final String id;
    private final String correctPin;
    private final double connectionFailureProbability;
    private final DoubleSupplier random;
    private long cash;
    private AtmState state;

    public Atm(String id, long cash, double connectionFailureProbability, String correctPin) {
        this(id, cash, connectionFailureProbability, correctPin, () -> ThreadLocalRandom.current().nextDouble());
    }

    Atm(String id, long cash, double connectionFailureProbability, String correctPin, DoubleSupplier random) {
        if (id == null || id.isBlank() || cash < 0 || correctPin == null || !correctPin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Требуются ID, неотрицательная сумма и PIN из четырёх цифр");
        }
        if (!(connectionFailureProbability >= 0 && connectionFailureProbability <= 1)) {
            throw new IllegalArgumentException("Вероятность должна быть от 0 до 1");
        }
        this.id = id;
        this.cash = cash;
        this.connectionFailureProbability = connectionFailureProbability;
        this.correctPin = correctPin;
        this.random = Objects.requireNonNull(random);
        this.state = cash == 0 ? new BlockedState() : new WaitingState();
    }

    public String id() {
        return id;
    }

    public long cash() {
        return cash;
    }

    public String stateName() {
        return state.name();
    }

    public Result enterPin(String pin) {
        return state.enterPin(this, pin);
    }

    public Result withdraw(long amount) {
        return state.withdraw(this, amount);
    }

    public Result finish() {
        return state.finish(this);
    }

    public Result loadCash(long amount) {
        return state.loadCash(this, amount);
    }

    void changeState(AtmState next) {
        state = next;
    }

    boolean bankUnavailable() {
        return random.getAsDouble() < connectionFailureProbability;
    }

    boolean validPin(String pin) {
        return correctPin.equals(pin);
    }

    void dispense(long amount) {
        cash -= amount;
    }

    boolean addCash(long amount) {
        if (amount <= 0 || amount > Long.MAX_VALUE - cash) {
            return false;
        }
        cash += amount;
        return true;
    }
}

package lab6;

import lab5.Atm;
import lab5.Result;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

final class AtmModel {
    private final Atm atm;
    private final List<AtmObserver> observers = new ArrayList<>();

    AtmModel(Atm atm) {
        this.atm = Objects.requireNonNull(atm);
    }

    String id() {
        return atm.id();
    }

    long cash() {
        return atm.cash();
    }

    String stateName() {
        return atm.stateName();
    }

    void addObserver(AtmObserver observer) {
        observers.add(Objects.requireNonNull(observer));
    }

    Result enterPin(String pin) {
        return apply(() -> atm.enterPin(pin));
    }

    Result withdraw(long amount) {
        return apply(() -> atm.withdraw(amount));
    }

    Result finish() {
        return apply(atm::finish);
    }

    Result loadCash(long amount) {
        return apply(() -> atm.loadCash(amount));
    }

    private Result apply(Supplier<Result> operation) {
        long previousCash = cash();
        String previousState = stateName();
        Result result = operation.get();
        if (previousCash != cash() || !previousState.equals(stateName())) {
            notifyObservers();
        }
        return result;
    }

    private void notifyObservers() {
        for (AtmObserver observer : List.copyOf(observers)) {
            observer.update();
        }
    }
}

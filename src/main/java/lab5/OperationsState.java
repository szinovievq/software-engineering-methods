package lab5;

final class OperationsState implements AtmState {
    @Override
    public String name() {
        return "Выполнение операций";
    }

    @Override
    public Result withdraw(Atm atm, long amount) {
        if (amount <= 0) {
            return Result.INVALID_AMOUNT;
        }
        if (amount > atm.cash()) {
            return Result.INSUFFICIENT_CASH;
        }
        if (atm.bankUnavailable()) {
            return Result.NO_CONNECTION;
        }
        atm.dispense(amount);
        if (atm.cash() == 0) {
            atm.changeState(new BlockedState());
        }
        return Result.CASH_DISPENSED;
    }

    @Override
    public Result finish(Atm atm) {
        atm.changeState(new WaitingState());
        return Result.SESSION_ENDED;
    }
}

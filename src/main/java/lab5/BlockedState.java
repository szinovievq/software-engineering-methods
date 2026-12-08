package lab5;

final class BlockedState implements AtmState {
    @Override
    public String name() {
        return "Заблокирован";
    }

    @Override
    public Result loadCash(Atm atm, long amount) {
        Result result = AtmState.super.loadCash(atm, amount);
        if (result == Result.CASH_LOADED) {
            atm.changeState(new WaitingState());
        }
        return result;
    }
}

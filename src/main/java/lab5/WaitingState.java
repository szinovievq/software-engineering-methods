package lab5;

final class WaitingState implements AtmState {
    @Override
    public String name() {
        return "Ожидание";
    }

    @Override
    public Result enterPin(Atm atm, String pin) {
        atm.changeState(new AuthenticationState());
        return atm.enterPin(pin);
    }
}

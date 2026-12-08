package lab5;

final class AuthenticationState implements AtmState {
    @Override
    public String name() {
        return "Аутентификация пользователя";
    }

    @Override
    public Result enterPin(Atm atm, String pin) {
        if (atm.bankUnavailable()) {
            return Result.NO_CONNECTION;
        }
        if (!atm.validPin(pin)) {
            return Result.WRONG_PIN;
        }
        atm.changeState(new OperationsState());
        return Result.AUTHENTICATED;
    }

    @Override
    public Result finish(Atm atm) {
        atm.changeState(new WaitingState());
        return Result.SESSION_ENDED;
    }
}

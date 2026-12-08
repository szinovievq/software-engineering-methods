package lab5;

interface AtmState {
    String name();

    default Result enterPin(Atm atm, String pin) {
        return Result.UNAVAILABLE;
    }

    default Result withdraw(Atm atm, long amount) {
        return Result.UNAVAILABLE;
    }

    default Result finish(Atm atm) {
        return Result.UNAVAILABLE;
    }

    default Result loadCash(Atm atm, long amount) {
        return atm.addCash(amount) ? Result.CASH_LOADED : Result.INVALID_AMOUNT;
    }
}

package lab6;

import java.io.PrintStream;

final class CashView implements AtmObserver {
    private final AtmModel model;
    private final PrintStream out;

    CashView(AtmModel model, PrintStream out) {
        this.model = model;
        this.out = out;
        model.addObserver(this);
    }

    @Override
    public void update() {
        out.printf("Остаток наличных: %d руб.%n", model.cash());
    }
}

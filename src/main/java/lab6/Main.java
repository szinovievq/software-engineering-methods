package lab6;

import lab5.Atm;

import java.util.Scanner;

public final class Main {
    public static void main(String[] args) {
        AtmModel model = new AtmModel(new Atm("ATM-008", 1000, 0, "1234"));
        AtmConsoleView consoleView = new AtmConsoleView(model, System.out);
        CashView cashView = new CashView(model, System.out);
        AtmController controller = new AtmController(model, consoleView);

        consoleView.update();
        cashView.update();
        try (Scanner input = new Scanner(System.in)) {
            controller.run(input);
        }
    }
}

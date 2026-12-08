package lab6;

import lab5.Result;

import java.util.Scanner;
import java.util.function.LongFunction;

final class AtmController {
    private final AtmModel model;
    private final AtmConsoleView view;

    AtmController(AtmModel model, AtmConsoleView view) {
        this.model = model;
        this.view = view;
    }

    void run(Scanner input) {
        view.showCommands();
        while (input.hasNextLine()) {
            String line = input.nextLine().strip();
            if (line.isEmpty()) {
                continue;
            }
            String[] parts = line.split("\\s+", 2);
            if (parts.length == 1) {
                switch (parts[0]) {
                    case "exit" -> { return; }
                    case "finish" -> view.showResult(model.finish());
                    default -> view.showCommandError();
                }
            } else {
                switch (parts[0]) {
                    case "pin" -> view.showResult(model.enterPin(parts[1]));
                    case "withdraw" -> executeAmount(parts[1], model::withdraw);
                    case "load" -> executeAmount(parts[1], model::loadCash);
                    default -> view.showCommandError();
                }
            }
        }
    }

    private void executeAmount(String input, LongFunction<Result> operation) {
        long amount;
        try {
            amount = Long.parseLong(input);
        } catch (NumberFormatException exception) {
            view.showResult(Result.INVALID_AMOUNT);
            return;
        }
        view.showResult(operation.apply(amount));
    }
}

package lab6;

import lab5.Result;

import java.io.PrintStream;

final class AtmConsoleView implements AtmObserver {
    private final AtmModel model;
    private final PrintStream out;

    AtmConsoleView(AtmModel model, PrintStream out) {
        this.model = model;
        this.out = out;
        model.addObserver(this);
    }

    @Override
    public void update() {
        out.printf("Состояние %s: %s%n", model.id(), model.stateName());
    }

    void showCommands() {
        out.println("""
                Команды банкомата
                  pin <PIN>        Ввести PIN (демонстрационный PIN: 1234)
                  withdraw <сумма> Выдать наличные
                  finish           Завершить сеанс
                  load <сумма>     Загрузить наличные
                  exit             Выйти из программы""");
    }

    void showResult(Result result) {
        out.println("Результат: " + result);
    }

    void showCommandError() {
        out.println("Неизвестная команда или неверное число аргументов.");
        showCommands();
    }
}

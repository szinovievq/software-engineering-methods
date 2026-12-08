package lab3.variant3;

import java.util.Random;

public class Client {
    private static final double SUPER_CHANCE = 0.2;

    private final Creator regular = new RegularFigureCreator();
    private final Creator superCreator = new SuperFigureCreator();
    private final Random random = new Random();

    public Figure nextFigure() {
        Creator creator = random.nextDouble() < SUPER_CHANCE ? superCreator : regular;
        return creator.createFigure();
    }

    public static void main(String[] args) {
        Client game = new Client();
        int regularCount = 0;
        int superCount = 0;

        for (int i = 1; i <= 20; i++) {
            Figure figure = game.nextFigure();
            System.out.println("Фигура " + i + ": " + figure.getName()
                    + ", клеток: " + figure.getCellCount());
            System.out.print(figure.draw());
            if (figure.getCellCount() > 4) {
                superCount++;
            } else {
                regularCount++;
            }
        }
        System.out.println("Обычных фигур: " + regularCount + ", супер-фигур: " + superCount);
    }
}

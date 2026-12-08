package lab3.variant3;

import java.util.Random;

public class SuperFigureCreator extends Creator {
    private final Random random = new Random();

    @Override
    public Figure createFigure() {
        switch (random.nextInt(4)) {
            case 0: return new SuperLine();
            case 1: return new SuperCross();
            case 2: return new SuperU();
            default: return new SuperSquare();
        }
    }
}

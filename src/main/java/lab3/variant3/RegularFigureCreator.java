package lab3.variant3;

import java.util.Random;

public class RegularFigureCreator extends Creator {
    private final Random random = new Random();

    @Override
    public Figure createFigure() {
        switch (random.nextInt(7)) {
            case 0: return new FigureI();
            case 1: return new FigureO();
            case 2: return new FigureT();
            case 3: return new FigureL();
            case 4: return new FigureJ();
            case 5: return new FigureS();
            default: return new FigureZ();
        }
    }
}

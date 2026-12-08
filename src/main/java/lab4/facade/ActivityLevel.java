package lab4.facade;

public enum ActivityLevel {
    LOW(1.2),
    MEDIUM(1.55),
    HIGH(1.725);

    private final double factor;

    ActivityLevel(double factor) {
        this.factor = factor;
    }

    double factor() {
        return factor;
    }
}

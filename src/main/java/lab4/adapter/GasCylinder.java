package lab4.adapter;

import java.util.Locale;

public class GasCylinder {
    private static final double GAS_CONSTANT = 8.31;

    protected double volume;
    protected final double mass;
    protected final double molar;

    public GasCylinder(double volume, double mass, double molar) {
        if (!Double.isFinite(volume) || volume <= 0
                || !Double.isFinite(mass) || mass < 0
                || !Double.isFinite(molar) || molar <= 0) {
            throw new IllegalArgumentException("Некорректные параметры баллона");
        }
        this.volume = volume;
        this.mass = mass;
        this.molar = molar;
    }

    public double getPressure(int temperature) {
        if (temperature < 0) {
            throw new IllegalArgumentException("Температура в кельвинах не может быть отрицательной");
        }
        return amountOfMatter() * GAS_CONSTANT * temperature / volume;
    }

    public double amountOfMatter() {
        return mass / molar;
    }

    @Override
    public String toString() {
        return String.format(Locale.ROOT, "Объем: %.3f м³, масса: %.3f кг, молярная масса: %.5f кг/моль",
                volume, mass, molar);
    }
}

package lab4.facade;

import java.util.Objects;

public class CalorieFacade {
    private final Asthenic asthenic = new Asthenic();
    private final Normosthenic normosthenic = new Normosthenic();
    private final Hypersthenic hypersthenic = new Hypersthenic();

    public double dailyCalories(double heightCm, double weightKg, int age, Sex sex,
                                BodyType bodyType, ActivityLevel activity) {
        Objects.requireNonNull(sex, "Пол");
        Objects.requireNonNull(bodyType, "Тип телосложения");
        Objects.requireNonNull(activity, "Уровень активности");
        if (!Double.isFinite(heightCm) || heightCm <= 0
                || !Double.isFinite(weightKg) || weightKg <= 0 || age <= 0) {
            throw new IllegalArgumentException("Рост, вес и возраст должны быть положительными");
        }

        BodyTypeCalculator calculator = switch (bodyType) {
            case ASTHENIC -> asthenic;
            case NORMOSTHENIC -> normosthenic;
            case HYPERSTHENIC -> hypersthenic;
        };
        double restingCalories = calculator.restingCalories(heightCm, weightKg, age, sex);
        double dailyCalories = restingCalories * activity.factor();
        if (!Double.isFinite(dailyCalories) || dailyCalories <= 0) {
            throw new IllegalArgumentException("Параметры вне области расчета");
        }
        return dailyCalories;
    }
}

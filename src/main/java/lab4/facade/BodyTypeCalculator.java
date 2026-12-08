package lab4.facade;

abstract class BodyTypeCalculator {
    private final double bodyTypeFactor;

    protected BodyTypeCalculator(double bodyTypeFactor) {
        this.bodyTypeFactor = bodyTypeFactor;
    }

    final double restingCalories(double heightCm, double weightKg, int age, Sex sex) {
        int sexAdjustment = sex == Sex.MALE ? 5 : -161;
        double restingEnergy = 9.99 * weightKg + 6.25 * heightCm - 4.92 * age + sexAdjustment;
        return restingEnergy * bodyTypeFactor;
    }
}

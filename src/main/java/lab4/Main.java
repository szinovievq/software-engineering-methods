package lab4;

import java.util.Locale;

import lab4.adapter.CylinderAdapter;
import lab4.adapter.CylinderOperations;
import lab4.facade.ActivityLevel;
import lab4.facade.BodyType;
import lab4.facade.CalorieFacade;
import lab4.facade.Sex;

public class Main {
    public static void main(String[] args) {
        demonstrateAdapter();
        demonstrateFacade();
    }

    private static void demonstrateAdapter() {
        System.out.println("Адаптер класса");
        CylinderOperations cylinder = new CylinderAdapter(0.05, 1.6, 0.032);
        System.out.println(cylinder.passport());
        double initialDp = cylinder.getDp(293, 313);

        cylinder.modifVolume(0.01);
        String passport = cylinder.passport();
        System.out.println(passport);
        System.out.println(initialDp);
    }

    private static void demonstrateFacade() {
        System.out.println("\nФасад");
        CalorieFacade facade = new CalorieFacade();
        double asthenic = facade.dailyCalories(175, 70, 30, Sex.MALE, BodyType.ASTHENIC, ActivityLevel.LOW);
        double normosthenic = facade.dailyCalories(175, 70, 30, Sex.MALE,
                BodyType.NORMOSTHENIC, ActivityLevel.MEDIUM);
        double hypersthenic = facade.dailyCalories(175, 70, 30, Sex.MALE,
                BodyType.HYPERSTHENIC, ActivityLevel.HIGH);

        System.out.printf(Locale.ROOT, "Астеник (низкая активность): %.2f ккал/сут%n", asthenic);
        System.out.printf(Locale.ROOT, "Нормостеник (средняя активность): %.2f ккал/сут%n", normosthenic);
        System.out.printf(Locale.ROOT, "Гиперстеник (высокая активность): %.2f ккал/сут%n", hypersthenic);
    }

}

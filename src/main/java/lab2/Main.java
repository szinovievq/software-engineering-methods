package lab2;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        demo();
        System.out.println();
        runTests();
    }

    private static void demo() {
        Car car = new Car("Lada Vesta", 90, 50, 8);
        Train train = new Train("Ласточка", 120);
        Airplane plane = new Airplane("Superjet 100", 800, 15800, 280);

        List<Vehicle> vehicles = List.of(car, train, plane);

        System.out.println("=== LSP: одинаковая поездка 200 км для любого Vehicle ===");
        for (Vehicle v : vehicles) {
            double time = v.travel(200);
            System.out.printf("%s: %.2f ч, пробег %.0f км%n", v, time, v.getMileage());
        }

        System.out.println("\n=== DIP: диспетчер получает список Vehicle через конструктор ===");
        Dispatcher dispatcher = new Dispatcher(vehicles);
        for (double distance : new double[]{100, 1000, 10000}) {
            Vehicle best = dispatcher.chooseFastest(distance);
            System.out.printf("%.0f км -> %s%n", distance, best == null ? "нет подходящего транспорта" : best);
        }

        List<Refuelable> refuelables = List.of(car, plane);
        double liters = refuelAll(refuelables);
        System.out.printf("%nЗалито топлива: %.1f л%n", liters);

        Flyable flyable = plane;
        flyable.takeOff();
        System.out.println("После takeOff(): в воздухе = " + flyable.isInAir());
        flyable.land();
        System.out.println("После land(): в воздухе = " + flyable.isInAir());
    }

    private static double refuelAll(List<Refuelable> list) {
        double total = 0;
        for (Refuelable r : list) {
            total += r.refuel(1_000_000);
        }
        return total;
    }

    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String name) {
        if (condition) {
            passed++;
            System.out.println("[ OK ] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    private static boolean throwsException(Runnable action) {
        try {
            action.run();
            return false;
        } catch (RuntimeException e) {
            return true;
        }
    }

    private static void runTests() {
        System.out.println("=== ТЕСТЫ ===");

        List<Vehicle> vehicles = List.of(
                new Car("Тест", 90, 50, 8),
                new Train("Тест", 120),
                new Airplane("Тест", 800, 15800, 280));
        for (Vehicle v : vehicles) {
            double expected = v.getTravelTime(300);
            double time = v.travel(300);
            check(v.getMileage() == 300, v.getType() + ": пробег увеличился на 300 км");
            check(time == expected && time > 0, v.getType() + ": время = getTravelTime()");
            check(throwsException(() -> v.travel(0)), v.getType() + ": travel(0) -> исключение");
        }

        Car car = new Car("Тест", 90, 50, 8);
        check(car.getRange() == 625, "Car: запас хода 50 л / 8 л на 100 км = 625 км");
        car.travel(100);
        check(car.getFuel() == 42, "Car: после 100 км осталось 42 л");
        check(car.refuel(100) == 8 && car.getFuel() == 50, "Car: заправка не больше объема бака");
        check(throwsException(() -> car.travel(1000)), "Car: 1000 км без дозаправки -> исключение");

        Train train = new Train("Тест", 120);
        check(train.canTravel(100_000), "Train: запас хода не ограничен");
        check(!(train instanceof Refuelable), "Train: не реализует Refuelable");

        Airplane plane = new Airplane("Тест", 800, 15800, 280);
        check(plane.getTravelTime(800) == 2.0, "Airplane: 800 км = 1 ч полёта + 1 ч взлет/посадка");
        plane.travel(800);
        check(!plane.isInAir(), "Airplane: travel() сам взлетает и садится");
        plane.takeOff();
        check(throwsException(plane::takeOff), "Airplane: повторный взлет -> исключение");
        plane.land();
        check(throwsException(plane::land), "Airplane: посадка на земле -> исключение");

        Dispatcher dispatcher = new Dispatcher(List.of(
                new Car("Тест", 90, 50, 8),
                new Train("Тест", 120),
                new Airplane("Тест", 800, 15800, 280)));
        check(dispatcher.chooseFastest(100) instanceof Train, "Dispatcher: на 100 км быстрее поезд");
        check(dispatcher.chooseFastest(1000) instanceof Airplane, "Dispatcher: на 1000 км быстрее самолет");
        check(dispatcher.send(1000) == 2.25, "Dispatcher: send(1000) возвращает время самолёта 2.25 ч");

        Dispatcher onlyCar = new Dispatcher(List.of(new Car("Тест", 90, 50, 8)));
        check(onlyCar.chooseFastest(5000) == null, "Dispatcher: машина не доедет 5000 км -> null");

        check(throwsException(() -> new Train("", 100)), "Vehicle: пустое название -> исключение");
        check(throwsException(() -> new Train("X", 0)), "Vehicle: скорость 0 -> исключение");

        System.out.printf("%nВсего: %d, успешно: %d, ошибок: %d%n", passed + failed, passed, failed);
    }
}

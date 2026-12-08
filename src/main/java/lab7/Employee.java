package lab7;

import java.time.LocalDate;
import java.util.Scanner;

public class Employee {
    private String name;
    private String position;
    private LocalDate hireDate;

    public Employee() {
        this("", "", LocalDate.now());
    }

    public Employee(String name, String position, LocalDate hireDate) {
        this.name = name;
        this.position = position;
        this.hireDate = hireDate;
    }

    public Employee(Employee source) {
        this(source.name, source.position, source.hireDate);
    }

    public Employee copy() {
        return new Employee(this);
    }

    public void read(Scanner input) {
        System.out.print("Имя: ");
        String newName = input.nextLine().strip();
        System.out.print("Должность: ");
        String newPosition = input.nextLine().strip();
        System.out.print("Дата приема (ГГГГ-ММ-ДД): ");
        LocalDate newHireDate = LocalDate.parse(input.nextLine().strip());
        if (newName.isEmpty() || newPosition.isEmpty()) {
            throw new IllegalArgumentException("Укажите имя и должность.");
        }
        name = newName;
        position = newPosition;
        hireDate = newHireDate;
    }

    public String describe() {
        return "%s | %s | принят %s | %s".formatted(name, position, hireDate, status());
    }

    protected String status() {
        return "Без статуса";
    }
}

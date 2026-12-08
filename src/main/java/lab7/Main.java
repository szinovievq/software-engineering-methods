package lab7;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class Main {
    public static void main(String[] args) {
        LocalDate hireDate = LocalDate.of(2024, 9, 2);
        Department sample = new Department("Отдел кадров", "+7 (495) 000-00-08");
        sample.addEmployee(new Employee("Анна Соколова", "Делопроизводитель", hireDate));
        sample.addEmployee(new ActiveEmployee("Иван Петров", "Инспектор", hireDate));
        sample.addEmployee(new DismissedEmployee("Ольга Смирнова", "Специалист", hireDate));
        Department department = new Department(sample);

        try (Scanner input = new Scanner(System.in)) {
            run(input, department);
        }
    }

    private static void run(Scanner input, Department department) {
        while (true) {
            System.out.println("""
                    1 — Показать список в текстовом формате
                    2 — Показать список в HTML
                    3 — Добавить работника
                    4 — Изменить данные отдела
                    0 — Выход""");
            System.out.print("Команда: ");
            if (!input.hasNextLine()) {
                return;
            }

            try {
                switch (input.nextLine().strip()) {
                    case "1" -> {
                        department.setOutputStrategy(new TextOutput());
                        department.print();
                    }
                    case "2" -> {
                        department.setOutputStrategy(new HtmlOutput());
                        department.print();
                    }
                    case "3" -> addEmployee(input, department);
                    case "4" -> department.read(input);
                    case "0" -> {
                        return;
                    }
                    default -> System.out.println("Неизвестная команда.");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Введите существующую дату в формате ГГГГ-ММ-ДД.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (NoSuchElementException e) {
                return;
            }
        }
    }

    private static void addEmployee(Scanner input, Department department) {
        System.out.print("Тип записи (1 — без статуса, 2 — работает, 3 — уволен): ");
        Employee employee = switch (input.nextLine().strip()) {
            case "1" -> new Employee();
            case "2" -> new ActiveEmployee();
            case "3" -> new DismissedEmployee();
            default -> throw new IllegalArgumentException("Неизвестный тип записи.");
        };
        employee.read(input);
        department.addEmployee(employee);
        System.out.println("Запись добавлена.");
    }
}

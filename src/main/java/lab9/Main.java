package lab9;

import lab7.ActiveEmployee;
import lab7.DismissedEmployee;
import lab7.Employee;
import lab7.HtmlOutput;
import lab7.TextOutput;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public final class Main {
    public static void main(String[] args) {
        LocalDate hireDate = LocalDate.of(2024, 9, 2);
        Department department = new Department("Отдел кадров", "+7 (495) 000-00-08");
        department.addEmployee(new Employee("Анна Соколова", "Делопроизводитель", hireDate));
        department.addEmployee(new ActiveEmployee("Иван Петров", "Инспектор", hireDate));
        department.addEmployee(new DismissedEmployee("Ольга Смирнова", "Специалист", hireDate));

        try (Scanner input = new Scanner(System.in)) {
            run(input, department, new DepartmentHistory());
        }
    }

    private static void run(Scanner input, Department department, DepartmentHistory history) {
        while (true) {
            System.out.println("""
                    1 — Показать дерево кадровых записей
                    2 — Показать список в текстовом формате
                    3 — Показать список в HTML
                    4 — Добавить работника
                    5 — Изменить данные отдела
                    6 — Сохранить снимок
                    7 — Восстановить снимок
                    0 — Выход""");
            System.out.print("Команда: ");
            if (!input.hasNextLine()) {
                return;
            }

            try {
                switch (input.nextLine().strip()) {
                    case "1" -> System.out.print(department.describeTree());
                    case "2" -> System.out.println(department.formatEmployees(new TextOutput()));
                    case "3" -> System.out.println(department.formatEmployees(new HtmlOutput()));
                    case "4" -> addEmployee(input, department);
                    case "5" -> updateDetails(input, department);
                    case "6" -> {
                        history.save(department);
                        System.out.println("Снимок сохранен.");
                    }
                    case "7" -> System.out.println(history.restore(department)
                            ? "Снимок восстановлен." : "Сначала сохраните снимок.");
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

    private static void updateDetails(Scanner input, Department department) {
        System.out.print("Название отдела: ");
        String name = input.nextLine().strip();
        System.out.print("Телефон отдела: ");
        department.updateDetails(name, input.nextLine().strip());
    }
}

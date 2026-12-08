package lab8;

import lab7.ActiveEmployee;
import lab7.Department;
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
        Department sample = new Department("Отдел кадров", "+7 (495) 000-00-08");
        sample.addEmployee(new Employee("Анна Соколова", "Делопроизводитель", hireDate));
        sample.addEmployee(new PersonnelNumberDecorator(
                new ActiveEmployee("Иван Петров", "Инспектор", hireDate), "0142"));
        sample.addEmployee(new ArchiveRecordDecorator(
                new PersonnelNumberDecorator(
                        new DismissedEmployee("Ольга Смирнова", "Специалист", hireDate), "0083"),
                "АРХ-2025-17"));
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

        if (employee instanceof ActiveEmployee || employee instanceof DismissedEmployee) {
            System.out.print("Табельный номер (Enter — пропустить): ");
            String personnelNumber = input.nextLine().strip();

            boolean dismissed = employee instanceof DismissedEmployee;
            if (!personnelNumber.isEmpty()) {
                employee = new PersonnelNumberDecorator(employee, personnelNumber);
            }
            if (dismissed) {
                System.out.print("Номер архивной записи (Enter — пропустить): ");
                String archiveRecord = input.nextLine().strip();
                if (!archiveRecord.isEmpty()) {
                    employee = new ArchiveRecordDecorator(employee, archiveRecord);
                }
            }
        }

        department.addEmployee(employee);
        System.out.println("Запись добавлена.");
    }
}

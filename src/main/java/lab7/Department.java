package lab7;

import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public final class Department {
    private String name;
    private String phone;
    private Employee[] employees = new Employee[0];
    private OutputStrategy output = new TextOutput();

    public Department() {
        this("", "");
    }

    public Department(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public Department(Department source) {
        this(source.name, source.phone);
        employees = Arrays.stream(source.employees).map(Employee::copy).toArray(Employee[]::new);
        output = source.output;
    }

    public void read(Scanner input) {
        System.out.print("Название отдела: ");
        String newName = input.nextLine().strip();
        System.out.print("Телефон отдела: ");
        String newPhone = input.nextLine().strip();
        if (newName.isEmpty() || newPhone.isEmpty()) {
            throw new IllegalArgumentException("Укажите название и телефон отдела.");
        }
        name = newName;
        phone = newPhone;
    }

    public void addEmployee(Employee employee) {
        Employee copy = employee.copy();
        employees = Arrays.copyOf(employees, employees.length + 1);
        employees[employees.length - 1] = copy;
    }

    public void setOutputStrategy(OutputStrategy output) {
        this.output = Objects.requireNonNull(output);
    }

    public void print() {
        System.out.printf("%s | %s%n", name, phone);
        if (employees.length == 0) {
            System.out.println("Список работников пуст.");
            return;
        }
        System.out.println(output.format(employees.clone()));
    }
}

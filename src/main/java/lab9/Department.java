package lab9;

import lab7.ActiveEmployee;
import lab7.DismissedEmployee;
import lab7.Employee;
import lab7.OutputStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Department {
    private static final String ACTIVE = "Действующие";
    private static final String DISMISSED = "Архив уволенных";
    private static final String UNSPECIFIED = "Без статуса";

    private final EmployeeHandler firstHandler = new EmployeeHandler(ActiveEmployee.class, ACTIVE,
            new EmployeeHandler(DismissedEmployee.class, DISMISSED,
                    new EmployeeHandler(Employee.class, UNSPECIFIED, null)));
    private PersonnelGroup root = new PersonnelGroup("Кадровые записи");
    private String name;
    private String phone;

    public Department(String name, String phone) {
        updateDetails(name, phone);
        PersonnelGroup current = root.addGroup("Текущий учет");
        current.addGroup(ACTIVE);
        current.addGroup(UNSPECIFIED);
        root.addGroup(DISMISSED);
    }

    public void updateDetails(String name, String phone) {
        if (name.isBlank() || phone.isBlank()) {
            throw new IllegalArgumentException("Укажите название и телефон отдела.");
        }
        this.name = name;
        this.phone = phone;
    }

    public void addEmployee(Employee employee) {
        firstHandler.handle(Objects.requireNonNull(employee), root);
    }

    public String describeTree() {
        StringBuilder tree = new StringBuilder(header()).append(System.lineSeparator());
        root.appendTree(tree, 0);
        return tree.toString();
    }

    public String formatEmployees(OutputStrategy output) {
        List<Employee> employees = new ArrayList<>();
        root.collectEmployees(employees);
        String entries = employees.isEmpty()
                ? "Список работников пуст."
                : output.format(employees.toArray(Employee[]::new));
        return header() + System.lineSeparator() + entries;
    }

    public Memento save() {
        return new Memento(name, phone, root.copy());
    }

    public void restore(Memento memento) {
        root = memento.root.copy();
        name = memento.name;
        phone = memento.phone;
    }

    private String header() {
        return name + " | " + phone;
    }

    public static final class Memento {
        private final String name;
        private final String phone;
        private final PersonnelGroup root;

        private Memento(String name, String phone, PersonnelGroup root) {
            this.name = name;
            this.phone = phone;
            this.root = root;
        }
    }
}

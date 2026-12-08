package lab8;

import lab7.Employee;

import java.util.Objects;
import java.util.Scanner;

public abstract class EmployeeDecorator extends Employee {
    protected final Employee employee;

    protected EmployeeDecorator(Employee employee) {
        this.employee = Objects.requireNonNull(employee);
    }

    @Override
    public final void read(Scanner input) {
        employee.read(input);
    }

    @Override
    public String describe() {
        return employee.describe();
    }

    @Override
    public abstract EmployeeDecorator copy();
}

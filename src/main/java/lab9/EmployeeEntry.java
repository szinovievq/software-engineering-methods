package lab9;

import lab7.Employee;

import java.util.List;

final class EmployeeEntry implements PersonnelNode {
    private final Employee employee;

    EmployeeEntry(Employee employee) {
        this.employee = employee.copy();
    }

    @Override
    public EmployeeEntry copy() {
        return new EmployeeEntry(employee);
    }

    @Override
    public void appendTree(StringBuilder tree, int depth) {
        tree.append("  ".repeat(depth)).append("- ").append(employee.describe())
                .append(System.lineSeparator());
    }

    @Override
    public void collectEmployees(List<Employee> employees) {
        employees.add(employee.copy());
    }
}

package lab9;

import lab7.Employee;

final class EmployeeHandler {
    private final Class<? extends Employee> employeeType;
    private final String groupName;
    private final EmployeeHandler next;

    EmployeeHandler(Class<? extends Employee> employeeType, String groupName, EmployeeHandler next) {
        this.employeeType = employeeType;
        this.groupName = groupName;
        this.next = next;
    }

    void handle(Employee employee, PersonnelGroup root) {
        if (employeeType.isInstance(employee)) {
            PersonnelGroup group = root.findGroup(groupName);
            if (group == null) {
                throw new IllegalStateException("В дереве отсутствует группа (" + groupName + ").");
            }
            group.addEmployee(employee);
        } else if (next != null) {
            next.handle(employee, root);
        } else {
            throw new IllegalArgumentException("Для записи не найден обработчик.");
        }
    }
}

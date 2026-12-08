package lab7;

import java.time.LocalDate;

public final class DismissedEmployee extends Employee {
    public DismissedEmployee() {
        super();
    }

    public DismissedEmployee(String name, String position, LocalDate hireDate) {
        super(name, position, hireDate);
    }

    public DismissedEmployee(DismissedEmployee source) {
        super(source);
    }

    @Override
    public Employee copy() {
        return new DismissedEmployee(this);
    }

    @Override
    protected String status() {
        return "Уволен";
    }
}

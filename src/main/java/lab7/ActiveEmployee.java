package lab7;

import java.time.LocalDate;

public final class ActiveEmployee extends Employee {
    public ActiveEmployee() {
        super();
    }

    public ActiveEmployee(String name, String position, LocalDate hireDate) {
        super(name, position, hireDate);
    }

    public ActiveEmployee(ActiveEmployee source) {
        super(source);
    }

    @Override
    public Employee copy() {
        return new ActiveEmployee(this);
    }

    @Override
    protected String status() {
        return "Работает";
    }
}

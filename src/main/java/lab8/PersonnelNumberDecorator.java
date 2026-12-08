package lab8;

import lab7.Employee;

public final class PersonnelNumberDecorator extends EmployeeDecorator {
    private final String personnelNumber;

    public PersonnelNumberDecorator(Employee employee, String personnelNumber) {
        super(employee);
        this.personnelNumber = personnelNumber.strip();
        if (this.personnelNumber.isEmpty()) {
            throw new IllegalArgumentException("Укажите табельный номер.");
        }
    }

    @Override
    public String describe() {
        return super.describe() + " | табельный номер: " + personnelNumber;
    }

    @Override
    public PersonnelNumberDecorator copy() {
        return new PersonnelNumberDecorator(employee.copy(), personnelNumber);
    }
}

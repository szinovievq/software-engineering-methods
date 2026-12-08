package lab8;

import lab7.Employee;

public final class ArchiveRecordDecorator extends EmployeeDecorator {
    private final String archiveRecord;

    public ArchiveRecordDecorator(Employee employee, String archiveRecord) {
        super(employee);
        this.archiveRecord = archiveRecord.strip();
        if (this.archiveRecord.isEmpty()) {
            throw new IllegalArgumentException("Укажите номер архивной записи.");
        }
    }

    @Override
    public String describe() {
        return super.describe() + " | архивная запись: " + archiveRecord;
    }

    @Override
    public ArchiveRecordDecorator copy() {
        return new ArchiveRecordDecorator(employee.copy(), archiveRecord);
    }
}

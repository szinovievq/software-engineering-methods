package lab7;

import java.util.StringJoiner;

public final class TextOutput implements OutputStrategy {
    @Override
    public String format(Employee[] employees) {
        StringJoiner lines = new StringJoiner(System.lineSeparator());
        for (Employee employee : employees) {
            lines.add(employee.describe());
        }
        return lines.toString();
    }
}

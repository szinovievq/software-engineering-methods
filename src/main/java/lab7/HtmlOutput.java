package lab7;

import java.util.StringJoiner;

public final class HtmlOutput implements OutputStrategy {
    @Override
    public String format(Employee[] employees) {
        StringJoiner paragraphs = new StringJoiner(System.lineSeparator());
        for (Employee employee : employees) {
            paragraphs.add("<p>" + escape(employee.describe()) + "</p>");
        }
        return paragraphs.toString();
    }

    private String escape(String text) {
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;");
    }
}

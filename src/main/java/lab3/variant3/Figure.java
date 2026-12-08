package lab3.variant3;

public abstract class Figure {
    private final String name;
    private final String[] rows;

    protected Figure(String name, String... rows) {
        this.name = name;
        this.rows = rows;
    }

    public String getName() {
        return name;
    }

    public int getCellCount() {
        int count = 0;
        for (String row : rows) {
            for (char c : row.toCharArray()) {
                if (c == '#') {
                    count++;
                }
            }
        }
        return count;
    }

    public String draw() {
        StringBuilder sb = new StringBuilder();
        for (String row : rows) {
            sb.append(row.replace("#", "██").replace(".", "  ")).append("\n");
        }
        return sb.toString();
    }
}

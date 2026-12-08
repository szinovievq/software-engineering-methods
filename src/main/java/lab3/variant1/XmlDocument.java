package lab3.variant1;

import java.util.ArrayList;
import java.util.List;

public class XmlDocument {
    private final List<String> parts = new ArrayList<>();
    private boolean hashValid;

    public void add(String part) {
        parts.add(part);
    }

    public boolean isHashValid() {
        return hashValid;
    }

    public void setHashValid(boolean hashValid) {
        this.hashValid = hashValid;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<article>\n");
        for (String part : parts) {
            sb.append("  ").append(part).append("\n");
        }
        return sb.append("</article>").toString();
    }
}

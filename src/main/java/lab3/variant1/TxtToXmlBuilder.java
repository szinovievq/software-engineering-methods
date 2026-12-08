package lab3.variant1;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.List;

public class TxtToXmlBuilder extends Builder {
    private final List<String> lines;
    private final XmlDocument document = new XmlDocument();

    public TxtToXmlBuilder(List<String> lines) {
        if (lines.size() < 4) {
            throw new IllegalArgumentException(
                    "Статья должна содержать заголовок, авторов, текст и хеш-код");
        }
        this.lines = lines;
    }

    private String articleText() {
        return String.join("\n", lines.subList(2, lines.size() - 1));
    }

    public static String hash(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(text.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private static String escape(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&apos;");
    }

    @Override
    public void buildTitle() {
        document.add("<title>" + escape(lines.get(0)) + "</title>");
    }

    @Override
    public void buildAuthors() {
        document.add("<authors>" + escape(lines.get(1)) + "</authors>");
    }

    @Override
    public void buildText() {
        document.add("<text>" + escape(articleText()) + "</text>");
    }

    @Override
    public void buildHash() {
        String declared = lines.get(lines.size() - 1).trim();
        boolean valid = declared.equalsIgnoreCase(hash(articleText()));
        document.setHashValid(valid);
        document.add("<hash valid=\"" + valid + "\">" + escape(declared) + "</hash>");
    }

    @Override
    public XmlDocument getResult() {
        return document;
    }
}

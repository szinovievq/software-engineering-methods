package lab3.variant1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Client {

    static XmlDocument convert(Path txt) throws IOException {
        List<String> lines = Files.readAllLines(txt, StandardCharsets.UTF_8);
        Builder builder = new TxtToXmlBuilder(lines);
        Director director = new Director(builder);
        director.construct();
        XmlDocument result = builder.getResult();

        Path xml = Path.of(txt.toString().replaceAll("\\.txt$", ".xml"));
        Files.writeString(xml, result.toString(), StandardCharsets.UTF_8);
        return result;
    }

    public static void main(String[] args) throws IOException {
        Path dir = Files.createTempDirectory("lab3_variant1");

        String text = "Текст 1234234234234\n"
                + "Текст7686846456.";
        Path ok = dir.resolve("article_ok.txt");
        Files.writeString(ok, "Порождающие паттерны\n"
                + text + "\n" + TxtToXmlBuilder.hash(text), StandardCharsets.UTF_8);

        Path bad = dir.resolve("article_bad.txt");
        Files.writeString(bad, "Порождающие паттерны\nАвтор\n"
                + text + " Добавлено." + "\n" + TxtToXmlBuilder.hash(text), StandardCharsets.UTF_8);

        for (Path file : List.of(ok, bad)) {
            XmlDocument doc = convert(file);
            System.out.println("=== " + file.getFileName() + " ===");
            System.out.println(doc);
        }

        try {
            new TxtToXmlBuilder(List.of("Только заголовок"));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка формата: " + e.getMessage());
        }
    }
}

import java.io.*;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class FileReaderService {


    public Set<String> readUniqueLines(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            throw new FileNotFoundException("Файл не найден: " + filename);
        }

        System.err.println("Чтение файла: " + filename);
        Set<String> uniqueLines = new LinkedHashSet<>();
        int total = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                total++;
                // Убираем все проверки - просто добавляем строку
                uniqueLines.add(line);
                if (total % 100000 == 0) {
                    System.err.println("  Прочитано " + total + " строк");
                }
            }
        }

        System.err.println("Всего строк: " + total);
        System.err.println("Уникальных строк: " + uniqueLines.size());
        return uniqueLines;
    }

    public List<Row> parseRows(Set<String> lines) {
        List<Row> rows = new ArrayList<>();
        for (String line : lines) {
            rows.add(new Row(line));
        }
        return rows;
    }
}

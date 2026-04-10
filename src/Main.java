import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {
        String inputFile = "lng-4.txt";

        long startTime = System.currentTimeMillis();

        try {
            FileReaderService reader = new FileReaderService();
            GroupingService grouper = new GroupingService();
            OutputService output = new OutputService();

            Set<String> uniqueLines = reader.readUniqueLines(inputFile);
            List<Row> rows = reader.parseRows(uniqueLines);

            List<List<Row>> allGroups = grouper.groupRows(rows);
            List<List<Row>> filteredGroups = grouper.filterAndSortGroups(allGroups);

            long endTime = System.currentTimeMillis();

            System.out.println(filteredGroups.size());

            output.saveToFile(filteredGroups, "output.txt");

            System.err.println("Время: " + (endTime - startTime) + " ms");

        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
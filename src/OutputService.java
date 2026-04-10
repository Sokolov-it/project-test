import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class OutputService {
    public void saveToFile(List<List<Row>> groups, String filename) throws IOException {
        try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
            int num = 1;
            for (List<Row> g : groups) {
                w.println("Группа " + num++);
                for (Row r : g) {
                    w.println(r.getOriginal());
                }
                w.println();
            }
        }
    }
}

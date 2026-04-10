import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupingService {
    public List<List<Row>> groupRows(List<Row> rows) {
        if (rows.isEmpty()) return new ArrayList<>();

        int n = rows.size();
        UnionFind uf = new UnionFind(n);

        int maxCols = 0;
        for (Row row : rows) {
            maxCols = Math.max(maxCols, row.getColumnCount());
        }

        System.err.println("Максимум колонок: " + maxCols);

        for (int col = 0; col < maxCols; col++) {
            Map<String, List<Integer>> map = new HashMap<>();

            for (int i = 0; i < n; i++) {
                String val = rows.get(i).getValueAt(col);
                if (val != null) {
                    map.computeIfAbsent(val, k -> new ArrayList<>()).add(i);
                }
            }

            for (List<Integer> indices : map.values()) {
                if (indices.size() > 1) {
                    int first = indices.get(0);
                    for (int i = 1; i < indices.size(); i++) {
                        uf.union(first, indices.get(i));
                    }
                }
            }
        }

        Map<Integer, List<Row>> groupMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            groupMap.computeIfAbsent(uf.find(i), k -> new ArrayList<>()).add(rows.get(i));
        }

        return new ArrayList<>(groupMap.values());
    }

    public List<List<Row>> filterAndSortGroups(List<List<Row>> groups) {
        List<List<Row>> result = new ArrayList<>();
        for (List<Row> g : groups) {
            if (g.size() > 1) result.add(g);
        }
        result.sort((a, b) -> Integer.compare(b.size(), a.size()));
        return result;
    }

}

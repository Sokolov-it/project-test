import java.util.Objects;

public class Row {
    private final String original;
    private final String[] values;

    public Row(String line) {
        this.original = line;
        this.values = line.split(";", -1);
    }

    public String getOriginal() {
        return original;
    }

    public String getValueAt(int column) {
        if (column < 0 || column >= values.length) {
            return null;
        }
        String val = values[column];
        return (val == null || val.isEmpty()) ? null : val;
    }

    public boolean hasValueAt(int column) {
        return getValueAt(column) != null;
    }

    public int getColumnCount() {
        return values.length;
    }
}
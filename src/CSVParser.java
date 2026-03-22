import java.io.*;
import java.util.*;

public class CSVParser {
    private List<String> headers;

    public List<Map<String, String>> parse(String filePath) throws IOException {
        List<Map<String, String>> data = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            throw new IOException("File not found: " + filePath);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String headerLine = reader.readLine();
            if (headerLine == null || headerLine.trim().isEmpty()) {
                throw new IOException("CSV file is empty or has no headers");
            }

            this.headers = parseCSVLine(headerLine);

            String line;
            int lineNumber = 2;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                List<String> values = parseCSVLine(line);
                if (values.size() != headers.size()) {
                    System.out.println("⚠️  Line " + lineNumber + " has " + values.size() + 
                                     " columns (expected " + headers.size() + ")");
                }

                Map<String, String> row = new LinkedHashMap<>();
                for (int i = 0; i < headers.size(); i++) {
                    String value = (i < values.size()) ? values.get(i) : "";
                    row.put(headers.get(i), value);
                }
                data.add(row);
                lineNumber++;
            }
        }

        return data;
    }

    private List<String> parseCSVLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        boolean inQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                values.add(current.toString().trim());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        values.add(current.toString().trim());

        return values;
    }

    public List<String> getHeaders() {
        return headers;
    }
}

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class CSVAnalysis {
    private List<Map<String, String>> data;
    private List<String> headers;

    public CSVAnalysis(List<Map<String, String>> data, List<String> headers) {
        this.data = data;
        this.headers = headers;
    }

    public List<String> getHeaders() {
        return headers;
    }

    public void printSummary() {
        System.out.println("Total Rows: " + data.size());
        System.out.println("Total Columns: " + headers.size());
        System.out.println("\nColumn Names:");
        for (int i = 0; i < headers.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + headers.get(i));
        }
    }

    public void printColumnStats(String columnName) {
        List<String> values = data.stream()
                .map(row -> row.get(columnName))
                .filter(v -> v != null && !v.isEmpty())
                .collect(Collectors.toList());

        if (values.isEmpty()) {
            System.out.println("No data found for this column.");
            return;
        }

        System.out.println("Total values: " + values.size());
        System.out.println("Unique values: " + new HashSet<>(values).size());
        System.out.println("Empty cells: " + (data.size() - values.size()));

        // Try numeric statistics
        List<Double> numericValues = new ArrayList<>();
        for (String value : values) {
            try {
                numericValues.add(Double.parseDouble(value));
            } catch (NumberFormatException e) {
                // Not a number, skip
            }
        }

        if (!numericValues.isEmpty() && numericValues.size() == values.size()) {
            double sum = numericValues.stream().mapToDouble(Double::doubleValue).sum();
            double avg = sum / numericValues.size();
            double min = numericValues.stream().mapToDouble(Double::doubleValue).min().orElse(0);
            double max = numericValues.stream().mapToDouble(Double::doubleValue).max().orElse(0);

            System.out.println("\n📈 Numeric Statistics:");
            System.out.println("  Sum: " + String.format("%.2f", sum));
            System.out.println("  Average: " + String.format("%.2f", avg));
            System.out.println("  Min: " + String.format("%.2f", min));
            System.out.println("  Max: " + String.format("%.2f", max));
        } else {
            System.out.println("\n📊 Top 10 Most Frequent Values:");
            values.stream()
                    .collect(Collectors.groupingByConcurrent(
                            String::toString,
                            Collectors.counting()))
                    .entrySet().stream()
                    .sorted((a, b) -> b.getValue().compareTo(a.getValue()))
                    .limit(10)
                    .forEach(e -> System.out.println("  " + e.getKey() + ": " + e.getValue() + "x"));
        }
    }

    public List<Map<String, String>> filter(String columnName, String filterValue) {
        return data.stream()
                .filter(row -> {
                    String value = row.get(columnName);
                    return value != null && value.toLowerCase()
                            .contains(filterValue.toLowerCase());
                })
                .collect(Collectors.toList());
    }

    public List<Map<String, String>> sort(String columnName, boolean ascending) {
        List<Map<String, String>> sorted = new ArrayList<>(data);

        sorted.sort((row1, row2) -> {
            String val1 = row1.get(columnName);
            String val2 = row2.get(columnName);

            if (val1 == null) val1 = "";
            if (val2 == null) val2 = "";

            // Try numeric sort first
            try {
                double num1 = Double.parseDouble(val1);
                double num2 = Double.parseDouble(val2);
                int result = Double.compare(num1, num2);
                return ascending ? result : -result;
            } catch (NumberFormatException e) {
                // Fall back to string sort
                int result = val1.compareTo(val2);
                return ascending ? result : -result;
            }
        });

        return sorted;
    }

    public void exportReport(String filename) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("CSV DATA ANALYSIS REPORT");
            writer.println("═".repeat(50));
            writer.println("Generated: " + new Date());
            writer.println();

            writer.println("SUMMARY");
            writer.println("─".repeat(50));
            writer.println("Total Rows: " + data.size());
            writer.println("Total Columns: " + headers.size());
            writer.println();

            writer.println("COLUMN INFORMATION");
            writer.println("─".repeat(50));
            for (String header : headers) {
                List<String> values = data.stream()
                        .map(row -> row.get(header))
                        .filter(v -> v != null && !v.isEmpty())
                        .collect(Collectors.toList());

                writer.println("\nColumn: " + header);
                writer.println("  Non-empty values: " + values.size());
                writer.println("  Unique values: " + new HashSet<>(values).size());

                List<Double> numericValues = new ArrayList<>();
                for (String value : values) {
                    try {
                        numericValues.add(Double.parseDouble(value));
                    } catch (NumberFormatException e) {
                        // Skip
                    }
                }

                if (!numericValues.isEmpty() && numericValues.size() == values.size()) {
                    double sum = numericValues.stream().mapToDouble(Double::doubleValue).sum();
                    double avg = sum / numericValues.size();
                    writer.println("  Average: " + String.format("%.2f", avg));
                }
            }

            writer.println("\n\nSAMPLE DATA (First 10 rows)");
            writer.println("─".repeat(50));
            for (int i = 0; i < Math.min(10, data.size()); i++) {
                Map<String, String> row = data.get(i);
                writer.println("Row " + (i + 1) + ":");
                for (String header : headers) {
                    writer.println("  " + header + ": " + row.get(header));
                }
            }
        }
    }
}

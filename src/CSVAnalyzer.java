import java.io.*;
import java.util.*;

public class CSVAnalyzer {
    private CSVParser parser;
    private CSVAnalysis analyzer;
    private Scanner scanner;

    public CSVAnalyzer() {
        this.scanner = new Scanner(System.in);
        this.parser = new CSVParser();
    }

    public static void main(String[] args) {
        CSVAnalyzer app = new CSVAnalyzer();
        app.run();
    }

    public void run() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║       CSV DATA ANALYZER v1.0           ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        while (true) {
            if (analyzer == null) {
                showMainMenu();
            } else {
                showAnalysisMenu();
            }
        }
    }

    private void showMainMenu() {
        System.out.println("\n📂 Main Menu");
        System.out.println("1. Load CSV file");
        System.out.println("2. Exit");
        System.out.print("\nChoose option (1-2): ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> loadCSV();
            case 2 -> exitApp();
            default -> System.out.println("❌ Invalid choice. Try again.");
        }
    }

    private void showAnalysisMenu() {
        System.out.println("\n📊 Analysis Menu");
        System.out.println("1. View data summary");
        System.out.println("2. Column statistics");
        System.out.println("3. Filter data");
        System.out.println("4. Sort data");
        System.out.println("5. Export report");
        System.out.println("6. Load new file");
        System.out.println("7. Exit");
        System.out.print("\nChoose option (1-7): ");

        int choice = getIntInput();
        switch (choice) {
            case 1 -> viewSummary();
            case 2 -> columnStatistics();
            case 3 -> filterData();
            case 4 -> sortData();
            case 5 -> exportReport();
            case 6 -> loadCSV();
            case 7 -> exitApp();
            default -> System.out.println("❌ Invalid choice. Try again.");
        }
    }

    private void loadCSV() {
        System.out.print("\nEnter CSV file path: ");
        scanner.nextLine(); // consume newline
        String filePath = scanner.nextLine().trim();

        try {
            List<Map<String, String>> data = parser.parse(filePath);
            if (data.isEmpty()) {
                System.out.println("⚠️  File is empty or couldn't be read.");
                return;
            }
            this.analyzer = new CSVAnalysis(data, parser.getHeaders());
            System.out.println("✅ File loaded successfully!");
            System.out.println("📈 Rows: " + data.size() + " | Columns: " + parser.getHeaders().size());
        } catch (IOException e) {
            System.out.println("❌ Error loading file: " + e.getMessage());
        }
    }

    private void viewSummary() {
        System.out.println("\n📋 Data Summary");
        System.out.println("═══════════════════════════════════════");
        analyzer.printSummary();
    }

    private void columnStatistics() {
        List<String> headers = analyzer.getHeaders();
        System.out.println("\n📊 Available Columns:");
        for (int i = 0; i < headers.size(); i++) {
            System.out.println((i + 1) + ". " + headers.get(i));
        }
        System.out.print("Select column (1-" + headers.size() + "): ");
        int colIndex = getIntInput() - 1;

        if (colIndex < 0 || colIndex >= headers.size()) {
            System.out.println("❌ Invalid column.");
            return;
        }

        String columnName = headers.get(colIndex);
        System.out.println("\n📈 Statistics for: " + columnName);
        analyzer.printColumnStats(columnName);
    }

    private void filterData() {
        List<String> headers = analyzer.getHeaders();
        System.out.println("\n🔍 Filter Data");
        System.out.println("Available columns:");
        for (int i = 0; i < headers.size(); i++) {
            System.out.println((i + 1) + ". " + headers.get(i));
        }
        System.out.print("Select column to filter by (1-" + headers.size() + "): ");
        int colIndex = getIntInput() - 1;

        if (colIndex < 0 || colIndex >= headers.size()) {
            System.out.println("❌ Invalid column.");
            return;
        }

        System.out.print("Enter filter value: ");
        scanner.nextLine();
        String filterValue = scanner.nextLine().trim();

        String columnName = headers.get(colIndex);
        List<Map<String, String>> filtered = analyzer.filter(columnName, filterValue);

        System.out.println("\n✅ Found " + filtered.size() + " matching rows:");
        printTable(filtered, headers, 5);
    }

    private void sortData() {
        List<String> headers = analyzer.getHeaders();
        System.out.println("\n↕️ Sort Data");
        System.out.println("Available columns:");
        for (int i = 0; i < headers.size(); i++) {
            System.out.println((i + 1) + ". " + headers.get(i));
        }
        System.out.print("Select column to sort by (1-" + headers.size() + "): ");
        int colIndex = getIntInput() - 1;

        if (colIndex < 0 || colIndex >= headers.size()) {
            System.out.println("❌ Invalid column.");
            return;
        }

        System.out.print("Sort ascending? (y/n): ");
        scanner.nextLine();
        boolean ascending = scanner.nextLine().trim().toLowerCase().startsWith("y");

        String columnName = headers.get(colIndex);
        List<Map<String, String>> sorted = analyzer.sort(columnName, ascending);

        System.out.println("\n✅ Sorted by " + columnName + " (" + (ascending ? "ASC" : "DESC") + "):");
        printTable(sorted, headers, 10);
    }

    private void exportReport() {
        System.out.print("\nEnter output filename (e.g., report.txt): ");
        scanner.nextLine();
        String filename = scanner.nextLine().trim();

        try {
            analyzer.exportReport(filename);
            System.out.println("✅ Report exported to: " + filename);
        } catch (IOException e) {
            System.out.println("❌ Error exporting report: " + e.getMessage());
        }
    }

    private void printTable(List<Map<String, String>> data, List<String> headers, int maxRows) {
        if (data.isEmpty()) {
            System.out.println("(no data)");
            return;
        }

        int rows = Math.min(maxRows, data.size());
        System.out.println("┌" + "─".repeat(headers.size() * 15) + "┐");
        for (String header : headers) {
            System.out.print("│ " + padString(header, 13) + " ");
        }
        System.out.println("│");
        System.out.println("├" + "─".repeat(headers.size() * 15) + "┤");

        for (int i = 0; i < rows; i++) {
            Map<String, String> row = data.get(i);
            for (String header : headers) {
                String value = row.getOrDefault(header, "");
                System.out.print("│ " + padString(value, 13) + " ");
            }
            System.out.println("│");
        }
        System.out.println("└" + "─".repeat(headers.size() * 15) + "┘");

        if (data.size() > maxRows) {
            System.out.println("... and " + (data.size() - maxRows) + " more rows");
        }
    }

    private String padString(String s, int length) {
        if (s.length() > length) {
            return s.substring(0, length - 2) + "..";
        }
        return String.format("%-" + length + "s", s);
    }

    private int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
    }

    private void exitApp() {
        System.out.println("\n👋 Goodbye!");
        System.exit(0);
    }
}

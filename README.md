# CSV Data Analyzer 📊

A practical Java utility for analyzing CSV files with filtering, sorting, and reporting capabilities.

## Features

✅ **Load CSV Files** - Parse CSV files with robust error handling
✅ **Data Summary** - View row/column counts and headers
✅ **Column Statistics** - Get min/max/avg for numeric columns, frequency analysis for text
✅ **Filter Data** - Search for specific values across columns
✅ **Sort Data** - Sort by any column (numeric or alphabetic)
✅ **Export Reports** - Generate formatted analysis reports

## Quick Start

### 1. Compile the Project
```bash
cd CSVAnalyzer
javac -d bin src/*.java
```

### 2. Run the Application
```bash
java -cp bin CSVAnalyzer
```

### 3. Use the Sample Data
When prompted for a file path, enter:
```
sample_data.csv
```

## Project Structure
```
CSVAnalyzer/
├── src/
│   ├── CSVAnalyzer.java      # Main application & menu system
│   ├── CSVParser.java         # CSV parsing logic
│   └── CSVAnalysis.java       # Analysis engine
├── bin/                       # Compiled classes (after javac)
└── sample_data.csv           # Sample dataset
```

## Example Workflows

### View Employee Statistics
1. Load `sample_data.csv`
2. Choose "Column statistics"
3. Select "salary" column
4. See average, min, max salaries

### Find Engineering Department Staff
1. Choose "Filter data"
2. Select "department" column
3. Enter "Engineering"
4. View matching employees

### Export Analysis Report
1. Choose "Export report"
2. Enter filename (e.g., `analysis.txt`)
3. Report with full statistics is generated

## Supported CSV Format

Your CSV should have:
- First row as headers
- Comma-separated values
- Optional: quoted values containing commas

Example:
```csv
name,age,salary
Alice,32,75000
Bob,28,65000
```

## Key Classes

**CSVAnalyzer**
- Menu-driven interface
- User input handling
- Result display

**CSVParser**
- Reads CSV files
- Handles quoted values
- Detects column headers

**CSVAnalysis**
- Statistics calculation
- Filtering & sorting
- Report generation

## Technical Highlights

- ✅ Robust CSV parsing (handles quoted values)
- ✅ Numeric vs. text detection
- ✅ Lambda expressions & streams
- ✅ Error handling & validation
- ✅ Formatted console output
- ✅ LinkedHashMap for column order preservation

## Time to Complete
About 1-2 hours from scratch, including:
- Writing 3 classes (~300 lines total)
- Compiling & testing
- Trying sample workflows

## Next Steps to Extend

- Add CSV writing (save filtered/sorted data)
- Support more file formats (JSON, XML)
- Add data validation rules
- Create GUI with JavaFX
- Add charting capabilities
- Support large files with streaming

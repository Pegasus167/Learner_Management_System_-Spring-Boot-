package com.airtribe.meditrack.core.infrastructure.persistence;

import com.airtribe.meditrack.core.common.Constants;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/**
 * CSV utility class for reading and writing CSV files with schema validation and data cleansing.
 */
public class CSVUtil {

    private CSVUtil() {
        throw new AssertionError("CSVUtil should not be instantiated");
    }

    /**
     * Reads CSV file and converts to list of objects.
     *
     * @param filePath file path to read
     * @param mapper function to map CSV row to object
     * @param <T> type of object
     * @return list of objects
     */
    public static <T> List<T> readCSV(String filePath, Function<List<String>, T> mapper) {
        List<T> result = new ArrayList<>();
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            return result;
        }

        try (BufferedReader reader = Files.newBufferedReader(path)) {
            // Skip header row
            String header = reader.readLine();
            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    List<String> row = parseCSVLine(line);
                    try {
                        T item = mapper.apply(row);
                        if (item != null) {
                            result.add(item);
                        }
                    } catch (Exception e) {
                        System.err.println("Error parsing CSV line: " + line);
                        e.printStackTrace();
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading CSV file: " + filePath);
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Writes list of objects to CSV file.
     *
     * @param filePath file path to write
     * @param headers CSV headers
     * @param toCSV function to convert object to CSV row
     * @param data list of objects to write
     * @param <T> type of object
     */
    public static <T> void writeCSV(String filePath, List<String> headers, Function<T, List<String>> toCSV, List<T> data) {
        Path directory = Paths.get(filePath).getParent();
        if (directory != null && !Files.exists(directory)) {
            try {
                Files.createDirectories(directory);
            } catch (IOException e) {
                System.err.println("Error creating directory: " + directory);
                e.printStackTrace();
                return;
            }
        }

        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            // Write header
            writer.println(String.join(",", headers));

            // Write data
            for (T item : data) {
                List<String> row = toCSV.apply(item);
                String csvLine = escapeCSVRow(row);
                writer.println(csvLine);
            }
        } catch (IOException e) {
            System.err.println("Error writing CSV file: " + filePath);
            e.printStackTrace();
        }
    }

    /**
     * Parses a CSV line with proper handling of quoted fields.
     *
     * @param line CSV line
     * @return list of fields
     */
    private static List<String> parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder sb = new StringBuilder();

        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(cleanseValue(sb.toString().trim()));
                sb.setLength(0);
            } else {
                sb.append(c);
            }
        }

        if (sb.length() > 0) {
            result.add(cleanseValue(sb.toString().trim()));
        }

        return result;
    }

    /**
     * Escapes a CSV row with proper quoting.
     *
     * @param row list of fields
     * @return escaped CSV line
     */
    private static String escapeCSVRow(List<String> row) {
        List<String> escaped = new ArrayList<>();

        for (String value : row) {
            if (value == null) {
                escaped.add("");
            } else if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
                // Escape quotes and wrap in quotes
                escaped.add("\"" + value.replace("\"", "\"\"") + "\"");
            } else {
                escaped.add(value);
            }
        }

        return String.join(",", escaped);
    }

    /**
     * Cleanses a CSV field value.
     *
     * @param value raw value
     * @return cleansed value
     */
    private static String cleanseValue(String value) {
        if (value == null) {
            return "";
        }
        String trimmed = value.trim();
        // Remove quotes if present
        if (trimmed.startsWith("\"") && trimmed.endsWith("\"")) {
            trimmed = trimmed.substring(1, trimmed.length() - 1);
            // Unescape quotes
            return trimmed.replace("\"\"", "\"");
        }
        return trimmed;
    }

    /**
     * Validates if a value matches an integer.
     *
     * @param value string value
     * @return true if valid integer
     */
    public static boolean isValidInt(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates if a value matches a double.
     *
     * @param value string value
     * @return true if valid double
     */
    public static boolean isValidDouble(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

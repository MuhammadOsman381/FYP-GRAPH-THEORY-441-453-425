package com.collectionframework.parser;

import com.collectionframework.models.DataRecord;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for parsing CSV files into DataRecord objects.
 */
public class CSVParser {
    
    /**
     * Parse a CSV file and return a list of DataRecord objects.
     * 
     * @param filePath Path to the CSV file
     * @return List of DataRecord objects
     * @throws IOException If file cannot be read
     */
    public static List<DataRecord> parse(String filePath) throws IOException {
        List<DataRecord> records = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue; // Skip empty lines
                }
                
                DataRecord record = parseLine(line);
                if (record != null && record.getFieldCount() > 0) {
                    records.add(record);
                }
            }
        }
        
        return records;
    }
    
    /**
     * Parse a single CSV line into a DataRecord.
     * Handles quoted fields and escaped quotes.
     * 
     * @param line CSV line to parse
     * @return DataRecord object or null if line is invalid
     */
    private static DataRecord parseLine(String line) {
        DataRecord record = new DataRecord();
        List<String> fields = new ArrayList<>();
        
        boolean inQuotes = false;
        StringBuilder currentField = new StringBuilder();
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            
            if (c == '"') {
                if (inQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    // Escaped quote
                    currentField.append('"');
                    i++; // Skip next quote
                } else {
                    // Toggle quote state
                    inQuotes = !inQuotes;
                }
            } else if (c == ',' && !inQuotes) {
                // Field separator
                fields.add(currentField.toString().trim());
                currentField.setLength(0);
            } else {
                currentField.append(c);
            }
        }
        
        // Add the last field
        fields.add(currentField.toString().trim());
        
        // Create record from fields
        for (String field : fields) {
            record.addField(field);
        }
        
        return record;
    }
    
    /**
     * Parse CSV content from a string.
     * 
     * @param csvContent CSV content as string
     * @return List of DataRecord objects
     */
    public static List<DataRecord> parseFromString(String csvContent) {
        List<DataRecord> records = new ArrayList<>();
        String[] lines = csvContent.split("\n");
        
        for (String line : lines) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            
            DataRecord record = parseLine(line);
            if (record != null && record.getFieldCount() > 0) {
                records.add(record);
            }
        }
        
        return records;
    }
    
    /**
     * Validate if a file is a valid CSV file.
     * 
     * @param filePath Path to the file
     * @return true if file exists and has .csv extension
     */
    public static boolean isValidCSVFile(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return false;
        }
        
        File file = new File(filePath);
        if (!file.exists() || !file.isFile()) {
            return false;
        }
        
        String fileName = file.getName().toLowerCase();
        return fileName.endsWith(".csv");
    }
}


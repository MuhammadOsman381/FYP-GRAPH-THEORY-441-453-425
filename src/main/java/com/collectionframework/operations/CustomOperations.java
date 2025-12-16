package com.collectionframework.operations;

import com.collectionframework.collections.*;
import com.collectionframework.models.DataRecord;
import java.util.*;

/**
 * Class for performing custom operations like finding duplicates and statistics.
 */
public class CustomOperations {
    
    /**
     * Find duplicate elements in the collection.
     */
    public static String findDuplicates(CollectionHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or collection is empty.";
        }
        
        try {
            Map<String, Integer> frequency = new HashMap<>();
            List<DataRecord> records = extractRecords(handler);
            
            if (records == null) {
                return "Find duplicates not supported for " + handler.getCollectionType();
            }
            
            // Count frequency of each record
            for (DataRecord record : records) {
                String key = record.toString();
                frequency.put(key, frequency.getOrDefault(key, 0) + 1);
            }
            
            // Find duplicates
            List<String> duplicates = new ArrayList<>();
            for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
                if (entry.getValue() > 1) {
                    duplicates.add(entry.getKey() + " (appears " + entry.getValue() + " times)");
                }
            }
            
            StringBuilder result = new StringBuilder();
            if (duplicates.isEmpty()) {
                result.append("No duplicates found in the collection.");
            } else {
                result.append("Duplicates found (").append(duplicates.size()).append("):\n");
                for (int i = 0; i < duplicates.size(); i++) {
                    result.append(i + 1).append(". ").append(duplicates.get(i)).append("\n");
                }
            }
            
            return result.toString();
        } catch (Exception e) {
            return "Error finding duplicates: " + e.getMessage();
        }
    }
    
    /**
     * Calculate statistics for numeric fields.
     */
    public static String calculateStatistics(CollectionHandler handler, int fieldIndex) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or collection is empty.";
        }
        
        try {
            List<DataRecord> records = extractRecords(handler);
            if (records == null) {
                return "Statistics not supported for " + handler.getCollectionType();
            }
            
            if (records.isEmpty()) {
                return "Collection is empty. No statistics available.";
            }
            
            // Validate field index
            int maxFields = records.stream()
                .mapToInt(DataRecord::getFieldCount)
                .max()
                .orElse(0);
            
            if (fieldIndex < 0 || fieldIndex >= maxFields) {
                return "Error: Invalid field index. Valid range: 0 to " + (maxFields - 1);
            }
            
            // Extract numeric values
            List<Double> values = new ArrayList<>();
            for (DataRecord record : records) {
                String field = record.getField(fieldIndex);
                if (field != null && !field.trim().isEmpty()) {
                    try {
                        double value = Double.parseDouble(field.trim());
                        values.add(value);
                    } catch (NumberFormatException e) {
                        // Skip non-numeric values
                    }
                }
            }
            
            if (values.isEmpty()) {
                return "No numeric values found in field " + fieldIndex + ".";
            }
            
            // Calculate statistics
            double min = Collections.min(values);
            double max = Collections.max(values);
            double sum = values.stream().mapToDouble(Double::doubleValue).sum();
            double average = sum / values.size();
            int count = values.size();
            
            StringBuilder result = new StringBuilder();
            result.append("Statistics for field ").append(fieldIndex).append(":\n");
            result.append("Count: ").append(count).append("\n");
            result.append("Min: ").append(min).append("\n");
            result.append("Max: ").append(max).append("\n");
            result.append("Sum: ").append(sum).append("\n");
            result.append("Average: ").append(String.format("%.2f", average));
            
            return result.toString();
        } catch (Exception e) {
            return "Error calculating statistics: " + e.getMessage();
        }
    }
    
    /**
     * Get general statistics for the collection.
     */
    public static String getCollectionStatistics(CollectionHandler handler) {
        if (handler == null) {
            return "Error: Invalid handler.";
        }
        
        try {
            StringBuilder result = new StringBuilder();
            result.append("Collection Statistics:\n");
            result.append("Type: ").append(handler.getCollectionType()).append("\n");
            result.append("Size: ").append(handler.size()).append("\n");
            result.append("Empty: ").append(handler.isEmpty() ? "Yes" : "No").append("\n");
            
            if (!handler.isEmpty()) {
                List<DataRecord> records = extractRecords(handler);
                if (records != null && !records.isEmpty()) {
                    int maxFields = records.stream()
                        .mapToInt(DataRecord::getFieldCount)
                        .max()
                        .orElse(0);
                    result.append("Max fields per record: ").append(maxFields).append("\n");
                }
            }
            
            return result.toString();
        } catch (Exception e) {
            return "Error getting collection statistics: " + e.getMessage();
        }
    }
    
    /**
     * Extract records from handler into a list.
     */
    private static List<DataRecord> extractRecords(CollectionHandler handler) {
        List<DataRecord> records = new ArrayList<>();
        
        if (handler instanceof StackHandler) {
            StackHandler sh = (StackHandler) handler;
            records.addAll(sh.getStack());
        } else if (handler instanceof QueueHandler) {
            QueueHandler qh = (QueueHandler) handler;
            records.addAll(qh.getQueue());
        } else if (handler instanceof LinkedListHandler) {
            LinkedListHandler llh = (LinkedListHandler) handler;
            records.addAll(llh.getLinkedList());
        } else if (handler instanceof ArrayHandler) {
            ArrayHandler ah = (ArrayHandler) handler;
            records.addAll(ah.getArrayList());
        } else {
            // Tree and Graph don't support these operations
            return null;
        }
        
        return records;
    }
}


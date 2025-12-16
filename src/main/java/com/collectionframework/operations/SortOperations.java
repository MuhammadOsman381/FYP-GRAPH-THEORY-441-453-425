package com.collectionframework.operations;

import com.collectionframework.collections.*;
import com.collectionframework.models.DataRecord;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Class for performing sorting operations on collections.
 */
public class SortOperations {
    
    /**
     * Sort the collection based on the first field of each record.
     */
    public static String sort(CollectionHandler handler, boolean ascending) {
        if (handler == null) {
            return "Error: Invalid handler.";
        }
        
        try {
            if (handler.isEmpty()) {
                return "Collection is empty. Nothing to sort.";
            }
            
            List<DataRecord> records = extractRecords(handler);
            if (records == null) {
                return "Sort operation not supported for " + handler.getCollectionType();
            }
            
            // Sort based on first field
            Comparator<DataRecord> comparator = Comparator.comparing(
                record -> record.getFirstField() != null ? record.getFirstField() : ""
            );
            
            if (!ascending) {
                comparator = comparator.reversed();
            }
            
            Collections.sort(records, comparator);
            
            // Reload sorted records
            handler.clear();
            handler.loadData(records);
            
            String order = ascending ? "ascending" : "descending";
            return "Collection sorted in " + order + " order.\n" + handler.display();
        } catch (Exception e) {
            return "Error sorting collection: " + e.getMessage();
        }
    }
    
    /**
     * Sort by a specific field index.
     */
    public static String sortByField(CollectionHandler handler, int fieldIndex, boolean ascending) {
        if (handler == null) {
            return "Error: Invalid handler.";
        }
        
        try {
            if (handler.isEmpty()) {
                return "Collection is empty. Nothing to sort.";
            }
            
            List<DataRecord> records = extractRecords(handler);
            if (records == null) {
                return "Sort operation not supported for " + handler.getCollectionType();
            }
            
            // Validate field index
            int maxFields = records.stream()
                .mapToInt(DataRecord::getFieldCount)
                .max()
                .orElse(0);
            
            if (fieldIndex < 0 || fieldIndex >= maxFields) {
                return "Error: Invalid field index. Valid range: 0 to " + (maxFields - 1);
            }
            
            final int fieldIdx = fieldIndex;
            Comparator<DataRecord> comparator = Comparator.comparing(
                record -> {
                    String field = record.getField(fieldIdx);
                    return field != null ? field : "";
                }
            );
            
            if (!ascending) {
                comparator = comparator.reversed();
            }
            
            Collections.sort(records, comparator);
            
            // Reload sorted records
            handler.clear();
            handler.loadData(records);
            
            String order = ascending ? "ascending" : "descending";
            return "Collection sorted by field " + fieldIndex + " in " + order + " order.\n" + handler.display();
        } catch (Exception e) {
            return "Error sorting collection: " + e.getMessage();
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
            // Tree and Graph don't support sorting in the traditional sense
            return null;
        }
        
        return records;
    }
    
    /**
     * Reverse the order of elements in the collection.
     */
    public static String reverse(CollectionHandler handler) {
        if (handler == null) {
            return "Error: Invalid handler.";
        }
        
        try {
            if (handler.isEmpty()) {
                return "Collection is empty. Nothing to reverse.";
            }
            
            List<DataRecord> records = extractRecords(handler);
            if (records == null) {
                return "Reverse operation not supported for " + handler.getCollectionType();
            }
            
            Collections.reverse(records);
            
            // Reload reversed records
            handler.clear();
            handler.loadData(records);
            
            return "Collection reversed.\n" + handler.display();
        } catch (Exception e) {
            return "Error reversing collection: " + e.getMessage();
        }
    }
}


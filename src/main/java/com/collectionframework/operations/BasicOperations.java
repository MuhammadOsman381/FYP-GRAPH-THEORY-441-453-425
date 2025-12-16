package com.collectionframework.operations;

import com.collectionframework.collections.*;
import com.collectionframework.models.DataRecord;
import java.util.List;

/**
 * Class for performing basic operations on collections.
 */
public class BasicOperations {
    
    /**
     * Add an element to the collection.
     */
    public static String add(CollectionHandler handler, DataRecord record) {
        if (handler == null || record == null) {
            return "Error: Invalid handler or record.";
        }
        
        try {
            if (handler instanceof StackHandler) {
                ((StackHandler) handler).push(record);
                return "Element added to Stack: " + record.toString();
            } else if (handler instanceof QueueHandler) {
                ((QueueHandler) handler).enqueue(record);
                return "Element added to Queue: " + record.toString();
            } else if (handler instanceof LinkedListHandler) {
                ((LinkedListHandler) handler).addLast(record);
                return "Element added to LinkedList: " + record.toString();
            } else if (handler instanceof ArrayHandler) {
                ((ArrayHandler) handler).add(record);
                return "Element added to Array: " + record.toString();
            } else {
                return "Add operation not supported for " + handler.getCollectionType();
            }
        } catch (Exception e) {
            return "Error adding element: " + e.getMessage();
        }
    }
    
    /**
     * Remove an element from the collection.
     */
    public static String remove(CollectionHandler handler) {
        if (handler == null) {
            return "Error: Invalid handler.";
        }
        
        try {
            if (handler.isEmpty()) {
                return "Collection is empty. Nothing to remove.";
            }
            
            DataRecord removed = null;
            if (handler instanceof StackHandler) {
                removed = ((StackHandler) handler).pop();
            } else if (handler instanceof QueueHandler) {
                removed = ((QueueHandler) handler).dequeue();
            } else if (handler instanceof LinkedListHandler) {
                removed = ((LinkedListHandler) handler).removeFirst();
            } else if (handler instanceof ArrayHandler) {
                removed = ((ArrayHandler) handler).remove(0);
            } else {
                return "Remove operation not supported for " + handler.getCollectionType();
            }
            
            if (removed != null) {
                return "Element removed: " + removed.toString();
            } else {
                return "Failed to remove element.";
            }
        } catch (Exception e) {
            return "Error removing element: " + e.getMessage();
        }
    }
    
    /**
     * Search for an element in the collection.
     */
    public static String search(CollectionHandler handler, String searchValue) {
        if (handler == null || searchValue == null) {
            return "Error: Invalid handler or search value.";
        }
        
        try {
            if (handler.isEmpty()) {
                return "Collection is empty.";
            }
            
            StringBuilder result = new StringBuilder();
            result.append("Search results for '").append(searchValue).append("':\n");
            
            if (handler instanceof StackHandler) {
                StackHandler sh = (StackHandler) handler;
                int index = sh.size() - 1;
                boolean found = false;
                for (DataRecord record : sh.getStack()) {
                    if (record.toString().contains(searchValue)) {
                        result.append("Found at index ").append(index).append(": ").append(record.toString()).append("\n");
                        found = true;
                    }
                    index--;
                }
                if (!found) {
                    result.append("Not found.");
                }
            } else if (handler instanceof QueueHandler) {
                QueueHandler qh = (QueueHandler) handler;
                int index = 0;
                boolean found = false;
                for (DataRecord record : qh.getQueue()) {
                    if (record.toString().contains(searchValue)) {
                        result.append("Found at index ").append(index).append(": ").append(record.toString()).append("\n");
                        found = true;
                    }
                    index++;
                }
                if (!found) {
                    result.append("Not found.");
                }
            } else if (handler instanceof LinkedListHandler) {
                LinkedListHandler llh = (LinkedListHandler) handler;
                boolean found = false;
                for (int i = 0; i < llh.size(); i++) {
                    DataRecord record = llh.get(i);
                    if (record != null && record.toString().contains(searchValue)) {
                        result.append("Found at index ").append(i).append(": ").append(record.toString()).append("\n");
                        found = true;
                    }
                }
                if (!found) {
                    result.append("Not found.");
                }
            } else if (handler instanceof ArrayHandler) {
                ArrayHandler ah = (ArrayHandler) handler;
                boolean found = false;
                for (int i = 0; i < ah.size(); i++) {
                    DataRecord record = ah.get(i);
                    if (record != null && record.toString().contains(searchValue)) {
                        result.append("Found at index ").append(i).append(": ").append(record.toString()).append("\n");
                        found = true;
                    }
                }
                if (!found) {
                    result.append("Not found.");
                }
            } else if (handler instanceof TreeHandler) {
                TreeHandler th = (TreeHandler) handler;
                boolean found = th.search(searchValue);
                if (found) {
                    result.append("Found in tree: ").append(searchValue);
                } else {
                    result.append("Not found.");
                }
            } else {
                return "Search operation not supported for " + handler.getCollectionType();
            }
            
            return result.toString();
        } catch (Exception e) {
            return "Error searching: " + e.getMessage();
        }
    }
    
    /**
     * Display all elements in the collection.
     */
    public static String display(CollectionHandler handler) {
        if (handler == null) {
            return "Error: Invalid handler.";
        }
        
        return handler.display();
    }
    
    /**
     * Get collection information.
     */
    public static String getInfo(CollectionHandler handler) {
        if (handler == null) {
            return "Error: Invalid handler.";
        }
        
        StringBuilder info = new StringBuilder();
        info.append("Collection Type: ").append(handler.getCollectionType()).append("\n");
        info.append("Size: ").append(handler.size()).append("\n");
        info.append("Empty: ").append(handler.isEmpty() ? "Yes" : "No").append("\n");
        
        return info.toString();
    }
}


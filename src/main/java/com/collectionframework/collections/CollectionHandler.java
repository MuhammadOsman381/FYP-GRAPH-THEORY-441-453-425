package com.collectionframework.collections;

import com.collectionframework.models.DataRecord;
import java.util.List;

/**
 * Interface for collection handlers.
 * Defines common operations for all collection types.
 */
public interface CollectionHandler {
    /**
     * Load data from CSV records into the collection.
     * 
     * @param records List of DataRecord objects to load
     */
    void loadData(List<DataRecord> records);
    
    /**
     * Display all elements in the collection.
     * 
     * @return String representation of all elements
     */
    String display();
    
    /**
     * Clear all elements from the collection.
     */
    void clear();
    
    /**
     * Get the size of the collection.
     * 
     * @return Number of elements in the collection
     */
    int size();
    
    /**
     * Check if the collection is empty.
     * 
    @return true if collection is empty
     */
    boolean isEmpty();
    
    /**
     * Get the type name of the collection.
     * 
     * @return Collection type name
     */
    String getCollectionType();
}


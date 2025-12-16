package com.collectionframework.collections;

import com.collectionframework.models.DataRecord;
import java.util.ArrayList;
import java.util.List;

/**
 * Handler for Array/ArrayList collection operations.
 */
public class ArrayHandler implements CollectionHandler {
    private ArrayList<DataRecord> arrayList;
    
    public ArrayHandler() {
        this.arrayList = new ArrayList<>();
    }
    
    @Override
    public void loadData(List<DataRecord> records) {
        clear();
        arrayList.addAll(records);
    }
    
    @Override
    public String display() {
        if (arrayList.isEmpty()) {
            return "Array is empty.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Array contents:\n");
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append("[").append(i).append("] ").append(arrayList.get(i).toString()).append("\n");
        }
        
        return sb.toString();
    }
    
    @Override
    public void clear() {
        arrayList.clear();
    }
    
    @Override
    public int size() {
        return arrayList.size();
    }
    
    @Override
    public boolean isEmpty() {
        return arrayList.isEmpty();
    }
    
    @Override
    public String getCollectionType() {
        return "Array";
    }
    
    /**
     * Add element at the end.
     */
    public void add(DataRecord record) {
        arrayList.add(record);
    }
    
    /**
     * Add element at specific index.
     */
    public void add(int index, DataRecord record) {
        if (index >= 0 && index <= arrayList.size()) {
            arrayList.add(index, record);
        }
    }
    
    /**
     * Remove element at index.
     */
    public DataRecord remove(int index) {
        if (index >= 0 && index < arrayList.size()) {
            return arrayList.remove(index);
        }
        return null;
    }
    
    /**
     * Get element at index.
     */
    public DataRecord get(int index) {
        if (index >= 0 && index < arrayList.size()) {
            return arrayList.get(index);
        }
        return null;
    }
    
    /**
     * Get the underlying array list.
     */
    public ArrayList<DataRecord> getArrayList() {
        return arrayList;
    }
}


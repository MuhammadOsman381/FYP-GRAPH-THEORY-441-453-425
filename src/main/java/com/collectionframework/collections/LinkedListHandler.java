package com.collectionframework.collections;

import com.collectionframework.models.DataRecord;
import java.util.LinkedList;
import java.util.List;

/**
 * Handler for LinkedList collection operations.
 */
public class LinkedListHandler implements CollectionHandler {
    private LinkedList<DataRecord> linkedList;
    
    public LinkedListHandler() {
        this.linkedList = new LinkedList<>();
    }
    
    @Override
    public void loadData(List<DataRecord> records) {
        clear();
        linkedList.addAll(records);
    }
    
    @Override
    public String display() {
        if (linkedList.isEmpty()) {
            return "LinkedList is empty.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("LinkedList contents:\n");
        int index = 0;
        for (DataRecord record : linkedList) {
            sb.append("[").append(index++).append("] ").append(record.toString()).append("\n");
        }
        
        return sb.toString();
    }
    
    @Override
    public void clear() {
        linkedList.clear();
    }
    
    @Override
    public int size() {
        return linkedList.size();
    }
    
    @Override
    public boolean isEmpty() {
        return linkedList.isEmpty();
    }
    
    @Override
    public String getCollectionType() {
        return "LinkedList";
    }
    
    /**
     * Add element at the beginning.
     */
    public void addFirst(DataRecord record) {
        linkedList.addFirst(record);
    }
    
    /**
     * Add element at the end.
     */
    public void addLast(DataRecord record) {
        linkedList.addLast(record);
    }
    
    /**
     * Remove first element.
     */
    public DataRecord removeFirst() {
        return linkedList.pollFirst();
    }
    
    /**
     * Remove last element.
     */
    public DataRecord removeLast() {
        return linkedList.pollLast();
    }
    
    /**
     * Get element at index.
     */
    public DataRecord get(int index) {
        if (index >= 0 && index < linkedList.size()) {
            return linkedList.get(index);
        }
        return null;
    }
    
    /**
     * Get the underlying linked list.
     */
    public LinkedList<DataRecord> getLinkedList() {
        return linkedList;
    }
}


package com.collectionframework.collections;

import com.collectionframework.models.DataRecord;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Handler for Queue collection operations.
 */
public class QueueHandler implements CollectionHandler {
    private Queue<DataRecord> queue;
    
    public QueueHandler() {
        this.queue = new LinkedList<>();
    }
    
    @Override
    public void loadData(List<DataRecord> records) {
        clear();
        queue.addAll(records);
    }
    
    @Override
    public String display() {
        if (queue.isEmpty()) {
            return "Queue is empty.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Queue contents (front to rear):\n");
        int index = 1;
        for (DataRecord record : queue) {
            sb.append("[").append(index++).append("] ").append(record.toString()).append("\n");
        }
        
        return sb.toString();
    }
    
    @Override
    public void clear() {
        queue.clear();
    }
    
    @Override
    public int size() {
        return queue.size();
    }
    
    @Override
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    @Override
    public String getCollectionType() {
        return "Queue";
    }
    
    /**
     * Add an element to the queue.
     */
    public void enqueue(DataRecord record) {
        queue.offer(record);
    }
    
    /**
     * Remove and return the front element.
     */
    public DataRecord dequeue() {
        return queue.poll();
    }
    
    /**
     * Peek at the front element without removing it.
     */
    public DataRecord peek() {
        return queue.peek();
    }
    
    /**
     * Get the underlying queue.
     */
    public Queue<DataRecord> getQueue() {
        return queue;
    }
}


package com.collectionframework.collections;

import com.collectionframework.models.DataRecord;
import java.util.List;
import java.util.Stack;

/**
 * Handler for Stack collection operations.
 */
public class StackHandler implements CollectionHandler {
    private Stack<DataRecord> stack;
    
    public StackHandler() {
        this.stack = new Stack<>();
    }
    
    @Override
    public void loadData(List<DataRecord> records) {
        clear();
        for (DataRecord record : records) {
            stack.push(record);
        }
    }
    
    @Override
    public String display() {
        if (stack.isEmpty()) {
            return "Stack is empty.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Stack contents (top to bottom):\n");
        Stack<DataRecord> tempStack = new Stack<>();
        
        // Display without modifying the stack
        int index = stack.size();
        for (DataRecord record : stack) {
            sb.append("[").append(index--).append("] ").append(record.toString()).append("\n");
        }
        
        return sb.toString();
    }
    
    @Override
    public void clear() {
        stack.clear();
    }
    
    @Override
    public int size() {
        return stack.size();
    }
    
    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }
    
    @Override
    public String getCollectionType() {
        return "Stack";
    }
    
    /**
     * Push an element onto the stack.
     */
    public void push(DataRecord record) {
        stack.push(record);
    }
    
    /**
     * Pop an element from the stack.
     */
    public DataRecord pop() {
        if (stack.isEmpty()) {
            return null;
        }
        return stack.pop();
    }
    
    /**
     * Peek at the top element without removing it.
     */
    public DataRecord peek() {
        if (stack.isEmpty()) {
            return null;
        }
        return stack.peek();
    }
    
    /**
     * Get the underlying stack.
     */
    public Stack<DataRecord> getStack() {
        return stack;
    }
}


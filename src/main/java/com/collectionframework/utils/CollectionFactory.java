package com.collectionframework.utils;

import com.collectionframework.collections.*;

/**
 * Factory class for creating collection handlers.
 */
public class CollectionFactory {
    
    /**
     * Create a collection handler based on the collection type name.
     * 
     * @param collectionType Type of collection (Stack, Queue, LinkedList, Array, Tree, Graph)
     * @return CollectionHandler instance or null if type is invalid
     */
    public static CollectionHandler createHandler(String collectionType) {
        if (collectionType == null) {
            return null;
        }
        
        switch (collectionType.toLowerCase()) {
            case "stack":
                return new StackHandler();
            case "queue":
                return new QueueHandler();
            case "linkedlist":
            case "linked list":
                return new LinkedListHandler();
            case "array":
                return new ArrayHandler();
            case "tree":
                return new TreeHandler();
            case "graph":
                return new GraphHandler(false); // Default to undirected
            default:
                return null;
        }
    }
    
    /**
     * Create a graph handler with specified direction.
     * 
     * @param directed true for directed graph, false for undirected
     * @return GraphHandler instance
     */
    public static GraphHandler createGraphHandler(boolean directed) {
        return new GraphHandler(directed);
    }
    
    /**
     * Get all available collection types.
     * 
     * @return Array of collection type names
     */
    public static String[] getAvailableTypes() {
        return new String[]{"Stack", "Queue", "LinkedList", "Array", "Tree", "Graph"};
    }
}


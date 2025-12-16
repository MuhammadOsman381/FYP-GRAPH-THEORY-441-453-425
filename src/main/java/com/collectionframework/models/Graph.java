package com.collectionframework.models;

import java.util.*;

/**
 * Graph data structure implementation using adjacency list.
 * Supports both directed and undirected graphs.
 */
public class Graph {
    private Map<String, List<Edge>> adjacencyList;
    private boolean directed;
    
    public Graph(boolean directed) {
        this.adjacencyList = new HashMap<>();
        this.directed = directed;
    }
    
    public Graph() {
        this(false); // Default to undirected
    }
    
    /**
     * Add a vertex to the graph.
     */
    public void addVertex(String vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new ArrayList<>());
        }
    }
    
    /**
     * Add an edge between two vertices.
     */
    public void addEdge(String from, String to, double weight) {
        addVertex(from);
        addVertex(to);
        adjacencyList.get(from).add(new Edge(to, weight));
        
        if (!directed) {
            adjacencyList.get(to).add(new Edge(from, weight));
        }
    }
    
    /**
     * Add an unweighted edge (weight = 1.0).
     */
    public void addEdge(String from, String to) {
        addEdge(from, to, 1.0);
    }
    
    /**
     * Get all vertices in the graph.
     */
    public Set<String> getVertices() {
        return new HashSet<>(adjacencyList.keySet());
    }
    
    /**
     * Get neighbors of a vertex.
     */
    public List<Edge> getNeighbors(String vertex) {
        return adjacencyList.getOrDefault(vertex, new ArrayList<>());
    }
    
    /**
     * Check if vertex exists.
     */
    public boolean hasVertex(String vertex) {
        return adjacencyList.containsKey(vertex);
    }
    
    /**
     * Check if edge exists.
     */
    public boolean hasEdge(String from, String to) {
        if (!adjacencyList.containsKey(from)) {
            return false;
        }
        return adjacencyList.get(from).stream()
                .anyMatch(edge -> edge.getTo().equals(to));
    }
    
    /**
     * Get the number of vertices.
     */
    public int getVertexCount() {
        return adjacencyList.size();
    }
    
    /**
     * Get the number of edges.
     */
    public int getEdgeCount() {
        int count = 0;
        for (List<Edge> edges : adjacencyList.values()) {
            count += edges.size();
        }
        return directed ? count : count / 2;
    }
    
    /**
     * Check if graph is directed.
     */
    public boolean isDirected() {
        return directed;
    }
    
    /**
     * Clear the graph.
     */
    public void clear() {
        adjacencyList.clear();
    }
    
    /**
     * Inner class to represent an edge.
     */
    public static class Edge {
        private String to;
        private double weight;
        
        public Edge(String to, double weight) {
            this.to = to;
            this.weight = weight;
        }
        
        public String getTo() {
            return to;
        }
        
        public double getWeight() {
            return weight;
        }
        
        @Override
        public String toString() {
            return "-> " + to + " (weight: " + weight + ")";
        }
    }
}


package com.collectionframework.collections;

import com.collectionframework.models.DataRecord;
import com.collectionframework.models.Graph;
import java.util.List;

/**
 * Handler for Graph collection operations.
 */
public class GraphHandler implements CollectionHandler {
    private Graph graph;
    private boolean directed;
    
    public GraphHandler(boolean directed) {
        this.directed = directed;
        this.graph = new Graph(directed);
    }
    
    public GraphHandler() {
        this(false); // Default to undirected
    }
    
    @Override
    public void loadData(List<DataRecord> records) {
        clear();
        graph = new Graph(directed);
        
        // Expect CSV format: source,destination,weight (or source,destination for unweighted)
        for (DataRecord record : records) {
            List<String> fields = record.getFields();
            if (fields.size() >= 2) {
                String from = fields.get(0).trim();
                String to = fields.get(1).trim();
                
                if (fields.size() >= 3) {
                    try {
                        double weight = Double.parseDouble(fields.get(2).trim());
                        graph.addEdge(from, to, weight);
                    } catch (NumberFormatException e) {
                        // If weight is not a number, use default weight of 1.0
                        graph.addEdge(from, to);
                    }
                } else {
                    graph.addEdge(from, to);
                }
            } else if (fields.size() == 1) {
                // Single vertex
                graph.addVertex(fields.get(0).trim());
            }
        }
    }
    
    @Override
    public String display() {
        if (graph.getVertexCount() == 0) {
            return "Graph is empty.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Graph structure (").append(directed ? "Directed" : "Undirected").append("):\n");
        sb.append("Vertices: ").append(graph.getVertexCount()).append("\n");
        sb.append("Edges: ").append(graph.getEdgeCount()).append("\n\n");
        sb.append("Adjacency List:\n");
        
        for (String vertex : graph.getVertices()) {
            sb.append(vertex).append(" -> ");
            List<Graph.Edge> neighbors = graph.getNeighbors(vertex);
            if (neighbors.isEmpty()) {
                sb.append("(no neighbors)");
            } else {
                for (int i = 0; i < neighbors.size(); i++) {
                    sb.append(neighbors.get(i).getTo());
                    if (neighbors.get(i).getWeight() != 1.0) {
                        sb.append("(").append(neighbors.get(i).getWeight()).append(")");
                    }
                    if (i < neighbors.size() - 1) {
                        sb.append(", ");
                    }
                }
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }
    
    @Override
    public void clear() {
        graph = new Graph(directed);
    }
    
    @Override
    public int size() {
        return graph.getVertexCount();
    }
    
    @Override
    public boolean isEmpty() {
        return graph.getVertexCount() == 0;
    }
    
    @Override
    public String getCollectionType() {
        return "Graph";
    }
    
    /**
     * Get the underlying graph.
     */
    public Graph getGraph() {
        return graph;
    }
    
    /**
     * Check if graph is directed.
     */
    public boolean isDirected() {
        return directed;
    }
}


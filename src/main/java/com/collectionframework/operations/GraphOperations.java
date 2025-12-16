package com.collectionframework.operations;

import com.collectionframework.collections.GraphHandler;
import com.collectionframework.models.Graph;
import java.util.*;

/**
 * Class for performing graph algorithms and operations.
 */
public class GraphOperations {
    
    /**
     * Breadth-First Search (BFS) starting from a given vertex.
     */
    public static String bfs(GraphHandler handler, String startVertex) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or graph is empty.";
        }
        
        Graph graph = handler.getGraph();
        if (!graph.hasVertex(startVertex)) {
            return "Error: Vertex '" + startVertex + "' not found in graph.";
        }
        
        try {
            Set<String> visited = new LinkedHashSet<>();
            Queue<String> queue = new LinkedList<>();
            
            queue.offer(startVertex);
            visited.add(startVertex);
            
            StringBuilder result = new StringBuilder();
            result.append("BFS traversal starting from '").append(startVertex).append("':\n");
            
            while (!queue.isEmpty()) {
                String current = queue.poll();
                result.append(current).append(" ");
                
                for (Graph.Edge edge : graph.getNeighbors(current)) {
                    String neighbor = edge.getTo();
                    if (!visited.contains(neighbor)) {
                        visited.add(neighbor);
                        queue.offer(neighbor);
                    }
                }
            }
            
            result.append("\n\nVisited vertices: ").append(visited.size());
            return result.toString();
        } catch (Exception e) {
            return "Error performing BFS: " + e.getMessage();
        }
    }
    
    /**
     * Depth-First Search (DFS) starting from a given vertex.
     */
    public static String dfs(GraphHandler handler, String startVertex) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or graph is empty.";
        }
        
        Graph graph = handler.getGraph();
        if (!graph.hasVertex(startVertex)) {
            return "Error: Vertex '" + startVertex + "' not found in graph.";
        }
        
        try {
            Set<String> visited = new LinkedHashSet<>();
            StringBuilder result = new StringBuilder();
            result.append("DFS traversal starting from '").append(startVertex).append("':\n");
            
            dfsRecursive(graph, startVertex, visited, result);
            
            result.append("\n\nVisited vertices: ").append(visited.size());
            return result.toString();
        } catch (Exception e) {
            return "Error performing DFS: " + e.getMessage();
        }
    }
    
    private static void dfsRecursive(Graph graph, String vertex, Set<String> visited, StringBuilder result) {
        visited.add(vertex);
        result.append(vertex).append(" ");
        
        for (Graph.Edge edge : graph.getNeighbors(vertex)) {
            String neighbor = edge.getTo();
            if (!visited.contains(neighbor)) {
                dfsRecursive(graph, neighbor, visited, result);
            }
        }
    }
    
    /**
     * Find shortest path using Dijkstra's algorithm.
     */
    public static String shortestPath(GraphHandler handler, String startVertex, String endVertex) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or graph is empty.";
        }
        
        Graph graph = handler.getGraph();
        if (!graph.hasVertex(startVertex)) {
            return "Error: Start vertex '" + startVertex + "' not found in graph.";
        }
        if (!graph.hasVertex(endVertex)) {
            return "Error: End vertex '" + endVertex + "' not found in graph.";
        }
        
        try {
            Map<String, Double> distances = new HashMap<>();
            Map<String, String> previous = new HashMap<>();
            Set<String> unvisited = new HashSet<>(graph.getVertices());
            
            // Initialize distances
            for (String vertex : graph.getVertices()) {
                distances.put(vertex, Double.MAX_VALUE);
            }
            distances.put(startVertex, 0.0);
            
            // Priority queue for vertices
            PriorityQueue<String> queue = new PriorityQueue<>(
                Comparator.comparingDouble(distances::get)
            );
            queue.offer(startVertex);
            
            while (!queue.isEmpty()) {
                String current = queue.poll();
                
                if (current.equals(endVertex)) {
                    break; // Found shortest path
                }
                
                if (!unvisited.contains(current)) {
                    continue;
                }
                unvisited.remove(current);
                
                for (Graph.Edge edge : graph.getNeighbors(current)) {
                    String neighbor = edge.getTo();
                    if (!unvisited.contains(neighbor)) {
                        continue;
                    }
                    
                    double newDistance = distances.get(current) + edge.getWeight();
                    if (newDistance < distances.get(neighbor)) {
                        distances.put(neighbor, newDistance);
                        previous.put(neighbor, current);
                        queue.offer(neighbor);
                    }
                }
            }
            
            // Reconstruct path
            if (distances.get(endVertex) == Double.MAX_VALUE) {
                return "No path found from '" + startVertex + "' to '" + endVertex + "'.";
            }
            
            List<String> path = new ArrayList<>();
            String current = endVertex;
            while (current != null) {
                path.add(0, current);
                current = previous.get(current);
            }
            
            StringBuilder result = new StringBuilder();
            result.append("Shortest path from '").append(startVertex)
                  .append("' to '").append(endVertex).append("':\n");
            result.append("Path: ").append(String.join(" -> ", path)).append("\n");
            result.append("Distance: ").append(distances.get(endVertex));
            
            return result.toString();
        } catch (Exception e) {
            return "Error finding shortest path: " + e.getMessage();
        }
    }
    
    /**
     * Topological Sort (for directed acyclic graphs).
     */
    public static String topologicalSort(GraphHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or graph is empty.";
        }
        
        if (!handler.isDirected()) {
            return "Error: Topological sort requires a directed graph.";
        }
        
        Graph graph = handler.getGraph();
        
        try {
            // Calculate in-degrees
            Map<String, Integer> inDegree = new HashMap<>();
            for (String vertex : graph.getVertices()) {
                inDegree.put(vertex, 0);
            }
            
            for (String vertex : graph.getVertices()) {
                for (Graph.Edge edge : graph.getNeighbors(vertex)) {
                    String neighbor = edge.getTo();
                    inDegree.put(neighbor, inDegree.get(neighbor) + 1);
                }
            }
            
            // Kahn's algorithm
            Queue<String> queue = new LinkedList<>();
            for (String vertex : graph.getVertices()) {
                if (inDegree.get(vertex) == 0) {
                    queue.offer(vertex);
                }
            }
            
            List<String> result = new ArrayList<>();
            while (!queue.isEmpty()) {
                String current = queue.poll();
                result.add(current);
                
                for (Graph.Edge edge : graph.getNeighbors(current)) {
                    String neighbor = edge.getTo();
                    inDegree.put(neighbor, inDegree.get(neighbor) - 1);
                    if (inDegree.get(neighbor) == 0) {
                        queue.offer(neighbor);
                    }
                }
            }
            
            // Check for cycle
            if (result.size() != graph.getVertexCount()) {
                return "Error: Graph contains a cycle. Topological sort not possible.";
            }
            
            StringBuilder output = new StringBuilder();
            output.append("Topological sort order:\n");
            output.append(String.join(" -> ", result));
            
            return output.toString();
        } catch (Exception e) {
            return "Error performing topological sort: " + e.getMessage();
        }
    }
    
    /**
     * Find all connected components in the graph.
     */
    public static String connectedComponents(GraphHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or graph is empty.";
        }
        
        Graph graph = handler.getGraph();
        
        try {
            Set<String> visited = new HashSet<>();
            List<List<String>> components = new ArrayList<>();
            
            for (String vertex : graph.getVertices()) {
                if (!visited.contains(vertex)) {
                    List<String> component = new ArrayList<>();
                    dfsComponent(graph, vertex, visited, component);
                    components.add(component);
                }
            }
            
            StringBuilder result = new StringBuilder();
            result.append("Connected Components (").append(components.size()).append("):\n\n");
            for (int i = 0; i < components.size(); i++) {
                result.append("Component ").append(i + 1).append(": ");
                result.append(String.join(", ", components.get(i))).append("\n");
            }
            
            return result.toString();
        } catch (Exception e) {
            return "Error finding connected components: " + e.getMessage();
        }
    }
    
    private static void dfsComponent(Graph graph, String vertex, Set<String> visited, List<String> component) {
        visited.add(vertex);
        component.add(vertex);
        
        for (Graph.Edge edge : graph.getNeighbors(vertex)) {
            String neighbor = edge.getTo();
            if (!visited.contains(neighbor)) {
                dfsComponent(graph, neighbor, visited, component);
            }
        }
    }
}


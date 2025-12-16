package com.collectionframework.operations;

import com.collectionframework.collections.TreeHandler;
import com.collectionframework.models.TreeNode;
import java.util.ArrayList;
import java.util.List;

/**
 * Class for performing tree operations and traversals.
 */
public class TreeOperations {
    
    /**
     * In-order traversal (Left, Root, Right).
     */
    public static String inOrderTraversal(TreeHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or tree is empty.";
        }
        
        try {
            List<String> result = new ArrayList<>();
            inOrderRecursive(handler.getRoot(), result);
            
            StringBuilder output = new StringBuilder();
            output.append("In-order traversal:\n");
            output.append(String.join(" -> ", result));
            
            return output.toString();
        } catch (Exception e) {
            return "Error performing in-order traversal: " + e.getMessage();
        }
    }
    
    private static void inOrderRecursive(TreeNode node, List<String> result) {
        if (node != null) {
            inOrderRecursive(node.getLeft(), result);
            result.add(node.getData());
            inOrderRecursive(node.getRight(), result);
        }
    }
    
    /**
     * Pre-order traversal (Root, Left, Right).
     */
    public static String preOrderTraversal(TreeHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or tree is empty.";
        }
        
        try {
            List<String> result = new ArrayList<>();
            preOrderRecursive(handler.getRoot(), result);
            
            StringBuilder output = new StringBuilder();
            output.append("Pre-order traversal:\n");
            output.append(String.join(" -> ", result));
            
            return output.toString();
        } catch (Exception e) {
            return "Error performing pre-order traversal: " + e.getMessage();
        }
    }
    
    private static void preOrderRecursive(TreeNode node, List<String> result) {
        if (node != null) {
            result.add(node.getData());
            preOrderRecursive(node.getLeft(), result);
            preOrderRecursive(node.getRight(), result);
        }
    }
    
    /**
     * Post-order traversal (Left, Right, Root).
     */
    public static String postOrderTraversal(TreeHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or tree is empty.";
        }
        
        try {
            List<String> result = new ArrayList<>();
            postOrderRecursive(handler.getRoot(), result);
            
            StringBuilder output = new StringBuilder();
            output.append("Post-order traversal:\n");
            output.append(String.join(" -> ", result));
            
            return output.toString();
        } catch (Exception e) {
            return "Error performing post-order traversal: " + e.getMessage();
        }
    }
    
    private static void postOrderRecursive(TreeNode node, List<String> result) {
        if (node != null) {
            postOrderRecursive(node.getLeft(), result);
            postOrderRecursive(node.getRight(), result);
            result.add(node.getData());
        }
    }
    
    /**
     * Search for a value in the tree.
     */
    public static String search(TreeHandler handler, String value) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or tree is empty.";
        }
        
        if (value == null || value.isEmpty()) {
            return "Error: Invalid search value.";
        }
        
        try {
            boolean found = handler.search(value);
            
            if (found) {
                return "Value '" + value + "' found in the tree.";
            } else {
                return "Value '" + value + "' not found in the tree.";
            }
        } catch (Exception e) {
            return "Error searching tree: " + e.getMessage();
        }
    }
    
    /**
     * Get the height of the tree.
     */
    public static String getHeight(TreeHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or tree is empty.";
        }
        
        try {
            int height = calculateHeight(handler.getRoot());
            
            return "Tree height: " + height;
        } catch (Exception e) {
            return "Error calculating tree height: " + e.getMessage();
        }
    }
    
    private static int calculateHeight(TreeNode node) {
        if (node == null) {
            return -1;
        }
        
        int leftHeight = calculateHeight(node.getLeft());
        int rightHeight = calculateHeight(node.getRight());
        
        return Math.max(leftHeight, rightHeight) + 1;
    }
    
    /**
     * Count the number of nodes in the tree.
     */
    public static String countNodes(TreeHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or tree is empty.";
        }
        
        try {
            int count = countNodesRecursive(handler.getRoot());
            
            return "Number of nodes: " + count;
        } catch (Exception e) {
            return "Error counting nodes: " + e.getMessage();
        }
    }
    
    private static int countNodesRecursive(TreeNode node) {
        if (node == null) {
            return 0;
        }
        
        return 1 + countNodesRecursive(node.getLeft()) + countNodesRecursive(node.getRight());
    }
    
    /**
     * Count the number of leaf nodes.
     */
    public static String countLeaves(TreeHandler handler) {
        if (handler == null || handler.isEmpty()) {
            return "Error: Invalid handler or tree is empty.";
        }
        
        try {
            int count = countLeavesRecursive(handler.getRoot());
            
            return "Number of leaf nodes: " + count;
        } catch (Exception e) {
            return "Error counting leaves: " + e.getMessage();
        }
    }
    
    private static int countLeavesRecursive(TreeNode node) {
        if (node == null) {
            return 0;
        }
        
        if (node.isLeaf()) {
            return 1;
        }
        
        return countLeavesRecursive(node.getLeft()) + countLeavesRecursive(node.getRight());
    }
}


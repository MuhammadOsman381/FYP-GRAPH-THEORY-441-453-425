package com.collectionframework.collections;

import com.collectionframework.models.DataRecord;
import com.collectionframework.models.TreeNode;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Handler for Tree collection operations.
 * Implements a binary search tree structure.
 */
public class TreeHandler implements CollectionHandler {
    private TreeNode root;
    private int size;
    
    public TreeHandler() {
        this.root = null;
        this.size = 0;
    }
    
    @Override
    public void loadData(List<DataRecord> records) {
        clear();
        for (DataRecord record : records) {
            String data = record.getFirstField();
            if (data != null && !data.isEmpty()) {
                insert(data);
            }
        }
    }
    
    /**
     * Insert a value into the binary search tree.
     */
    private void insert(String data) {
        root = insertRecursive(root, data);
        size++;
    }
    
    private TreeNode insertRecursive(TreeNode node, String data) {
        if (node == null) {
            return new TreeNode(data);
        }
        
        if (data.compareTo(node.getData()) < 0) {
            node.setLeft(insertRecursive(node.getLeft(), data));
        } else if (data.compareTo(node.getData()) > 0) {
            node.setRight(insertRecursive(node.getRight(), data));
        }
        // If equal, don't insert (avoid duplicates)
        
        return node;
    }
    
    @Override
    public String display() {
        if (root == null) {
            return "Tree is empty.";
        }
        
        StringBuilder sb = new StringBuilder();
        sb.append("Tree structure (level-order):\n");
        sb.append(levelOrderTraversal());
        
        return sb.toString();
    }
    
    /**
     * Level-order traversal of the tree.
     */
    public String levelOrderTraversal() {
        if (root == null) {
            return "Tree is empty.";
        }
        
        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        
        int level = 0;
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            sb.append("Level ").append(level).append(": ");
            
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                sb.append(node.getData()).append(" ");
                
                if (node.getLeft() != null) {
                    queue.offer(node.getLeft());
                }
                if (node.getRight() != null) {
                    queue.offer(node.getRight());
                }
            }
            
            sb.append("\n");
            level++;
        }
        
        return sb.toString();
    }
    
    @Override
    public void clear() {
        root = null;
        size = 0;
    }
    
    @Override
    public int size() {
        return size;
    }
    
    @Override
    public boolean isEmpty() {
        return root == null;
    }
    
    @Override
    public String getCollectionType() {
        return "Tree";
    }
    
    /**
     * Get the root of the tree.
     */
    public TreeNode getRoot() {
        return root;
    }
    
    /**
     * Search for a value in the tree.
     */
    public boolean search(String data) {
        return searchRecursive(root, data);
    }
    
    private boolean searchRecursive(TreeNode node, String data) {
        if (node == null) {
            return false;
        }
        
        if (data.equals(node.getData())) {
            return true;
        }
        
        if (data.compareTo(node.getData()) < 0) {
            return searchRecursive(node.getLeft(), data);
        } else {
            return searchRecursive(node.getRight(), data);
        }
    }
}


package com.collectionframework;

import com.collectionframework.gui.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Main entry point for the Collection Framework Operations application.
 */
public class Main {
    public static void main(String[] args) {
        // Run GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Use default look and feel if system L&F fails
                System.err.println("Warning: Could not set system look and feel.");
            }
            
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}


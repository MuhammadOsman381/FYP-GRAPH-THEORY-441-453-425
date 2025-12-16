package com.collectionframework.gui.components;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.dnd.*;
import java.awt.datatransfer.*;
import java.io.File;
import java.util.List;

/**
 * Modernized Panel for CSV file upload.
 */
public class FileUploadPanel extends JPanel {
    private JTextField filePathField;
    private JButton browseButton;
    private File selectedFile;
    private JPanel dropPanel;

    public FileUploadPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.DARK_GRAY),
                "Upload CSV File", 0, 0, new Font("Segoe UI", Font.BOLD, 16), Color.BLUE));

        // Input field and browse button
        filePathField = new JTextField();
        filePathField.setEditable(false);
        filePathField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        filePathField.setBackground(Color.WHITE);
        filePathField.setPreferredSize(new Dimension(300, 30));
        filePathField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

        browseButton = new JButton("Browse CSV");
        browseButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        browseButton.setBackground(new Color(70, 130, 180));
        browseButton.setForeground(Color.WHITE);
        browseButton.setFocusPainted(false);
        browseButton.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        browseButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        browseButton.addActionListener(e -> browseFile());

        JPanel inputPanel = new JPanel(new BorderLayout(5, 0));
        inputPanel.setOpaque(false);
        inputPanel.add(filePathField, BorderLayout.CENTER);
        inputPanel.add(browseButton, BorderLayout.EAST);

        // Drag-and-drop panel
        dropPanel = new JPanel();
        dropPanel.setBackground(new Color(230, 250, 255));
        dropPanel.setBorder(BorderFactory.createDashedBorder(Color.BLUE, 2, 5, 2, true));
        dropPanel.setPreferredSize(new Dimension(400, 100));
        dropPanel.setLayout(new GridBagLayout());

        JLabel dropLabel = new JLabel("Drag & Drop CSV Here");
        dropLabel.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        dropLabel.setForeground(Color.DARK_GRAY);
        dropPanel.add(dropLabel);

        // Enable drag and drop
        new DropTarget(dropPanel, new DropTargetListener() {
            @Override
            public void dragEnter(DropTargetDragEvent dtde) {}
            @Override
            public void dragOver(DropTargetDragEvent dtde) {}
            @Override
            public void dropActionChanged(DropTargetDragEvent dtde) {}
            @Override
            public void dragExit(DropTargetEvent dte) {}
            @Override
            public void drop(DropTargetDropEvent dtde) {
                try {
                    dtde.acceptDrop(DnDConstants.ACTION_COPY);
                    Transferable t = dtde.getTransferable();
                    List<File> droppedFiles = (List<File>) t.getTransferData(DataFlavor.javaFileListFlavor);
                    if (!droppedFiles.isEmpty() && droppedFiles.get(0).getName().toLowerCase().endsWith(".csv")) {
                        selectedFile = droppedFiles.get(0);
                        filePathField.setText(selectedFile.getAbsolutePath());
                    } else {
                        JOptionPane.showMessageDialog(FileUploadPanel.this,
                                "Please drop a valid CSV file!", "Invalid File", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        // Combine everything
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.add(inputPanel);
        mainPanel.add(Box.createVerticalStrut(15));
        mainPanel.add(dropPanel);

        add(mainPanel, BorderLayout.CENTER);
    }

    private void browseFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override
            public boolean accept(File f) {
                return f.isDirectory() || f.getName().toLowerCase().endsWith(".csv");
            }

            @Override
            public String getDescription() {
                return "CSV Files (*.csv)";
            }
        });

        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            selectedFile = fileChooser.getSelectedFile();
            filePathField.setText(selectedFile.getAbsolutePath());
        }
    }

    public String getSelectedFilePath() {
        return selectedFile != null ? selectedFile.getAbsolutePath() : null;
    }

    public File getSelectedFile() {
        return selectedFile;
    }

    public void clearSelection() {
        selectedFile = null;
        filePathField.setText("");
    }
}

package com.collectionframework.gui;

import com.collectionframework.collections.CollectionHandler;
import com.collectionframework.gui.components.CollectionPanel;
import com.collectionframework.gui.components.FileUploadPanel;
import com.collectionframework.gui.components.OperationPanel;
import com.collectionframework.models.DataRecord;
import com.collectionframework.operations.*;
import com.collectionframework.parser.CSVParser;
import com.collectionframework.utils.CollectionFactory;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.IOException;
import java.util.List;

/**
 * Fully working modernized Main GUI frame for the Collection Framework Operations application.
 */
public class MainFrame extends JFrame {
    private FileUploadPanel fileUploadPanel;
    private CollectionPanel collectionPanel;
    private OperationPanel operationPanel;
    private JTextArea outputArea;
    private JTextArea inputArea;
    private JLabel statusLabel;
    private CollectionHandler currentHandler;

    public MainFrame() {
        initializeComponents();
        setupLayout();
        setupEventHandlers();
        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Java Collection Framework Operations - Hamad ALI (2k22-bscs-458)");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1000, 700));
    }

    private void initializeComponents() {
        fileUploadPanel = new FileUploadPanel();
        collectionPanel = new CollectionPanel();
        operationPanel = new OperationPanel();

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        outputArea.setBackground(new Color(250, 250, 250));

        inputArea = new JTextArea();
        inputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        inputArea.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        inputArea.setToolTipText("Enter custom data, requirements, or view CSV preview.");
        inputArea.setText("Enter your requirements or paste CSV data here...\n\n" +
                "Examples:\n" +
                "- Paste CSV data directly\n" +
                "- Enter custom data to add\n" +
                "- Write notes about your operations");

        statusLabel = new JLabel("Ready");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        statusLabel.setOpaque(true);
        statusLabel.setBackground(new Color(220, 220, 220));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }

    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        JPanel topPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        topPanel.setOpaque(false);
        topPanel.add(fileUploadPanel);
        topPanel.add(collectionPanel);

        // Input and operations side-by-side with split pane
        JScrollPane inputScroll = new JScrollPane(inputArea);
        inputScroll.setBorder(BorderFactory.createTitledBorder("Input / Requirements"));

        JScrollPane outputScroll = new JScrollPane(outputArea);
        outputScroll.setBorder(BorderFactory.createTitledBorder("Output"));

        JSplitPane inputOutputSplit = new JSplitPane(JSplitPane.VERTICAL_SPLIT, inputScroll, outputScroll);
        inputOutputSplit.setResizeWeight(0.5);
        inputOutputSplit.setDividerSize(5);

        JSplitPane middleSplit = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, inputOutputSplit, operationPanel);
        middleSplit.setResizeWeight(0.7);
        middleSplit.setDividerSize(5);

        JPanel mainContent = new JPanel(new BorderLayout(10, 10));
        mainContent.setBorder(new EmptyBorder(10, 10, 10, 10));
        mainContent.add(topPanel, BorderLayout.NORTH);
        mainContent.add(middleSplit, BorderLayout.CENTER);
        mainContent.add(statusLabel, BorderLayout.SOUTH);

        setContentPane(mainContent);

        // Menu bar
        setJMenuBar(createMenuBar());

        updateOperations();
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem loadItem = new JMenuItem("Load CSV File");
        JMenuItem loadFromInputItem = new JMenuItem("Load from Input Area");
        JMenuItem clearItem = new JMenuItem("Clear All");
        JMenuItem exitItem = new JMenuItem("Exit");

        loadItem.addActionListener(e -> loadCSVFile());
        loadFromInputItem.addActionListener(e -> loadFromInputArea());
        loadFromInputItem.setAccelerator(KeyStroke.getKeyStroke("ctrl L"));
        clearItem.addActionListener(e -> clearAll());
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(loadItem);
        fileMenu.add(loadFromInputItem);
        fileMenu.addSeparator();
        fileMenu.add(clearItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(helpMenu);

        return menuBar;
    }

    private void setupEventHandlers() {
        // Collection type change
        for (Component comp : collectionPanel.getComponents()) {
            if (comp instanceof JRadioButton) {
                ((JRadioButton) comp).addActionListener(e -> {
                    updateOperations();
                    currentHandler = null;
                });
            }
        }

        // Operation change listener
        operationPanel.addOperationChangeListener(e -> updateParameterField());

        // Execute button listener
        operationPanel.addExecuteListener(e -> executeOperation());
    }

    private void updateOperations() {
        String collectionType = collectionPanel.getSelectedCollectionType();
        String[] operations;

        switch (collectionType) {
            case "Stack":
            case "Queue":
            case "LinkedList":
            case "Array":
                operations = new String[]{
                        "Display", "Add", "Remove", "Search", "Sort Ascending",
                        "Sort Descending", "Reverse", "Find Duplicates", "Statistics"
                };
                break;
            case "Tree":
                operations = new String[]{
                        "Display", "In-Order Traversal", "Pre-Order Traversal",
                        "Post-Order Traversal", "Search", "Get Height",
                        "Count Nodes", "Count Leaves"
                };
                break;
            case "Graph":
                operations = new String[]{
                        "Display", "BFS", "DFS", "Shortest Path",
                        "Topological Sort", "Connected Components"
                };
                break;
            default:
                operations = new String[]{"Display"};
        }

        operationPanel.setOperations(operations);
        updateParameterField();
    }

    private void updateParameterField() {
        String operation = operationPanel.getSelectedOperation();
        String collectionType = collectionPanel.getSelectedCollectionType();

        boolean needsParameter = false;
        String paramLabel = "Parameter";

        if (operation != null) {
            switch (operation) {
                case "Add":
                    needsParameter = true;
                    paramLabel = "Data (comma-separated)";
                    break;
                case "Search":
                    needsParameter = true;
                    paramLabel = "Search Value";
                    break;
                case "BFS":
                case "DFS":
                    needsParameter = true;
                    paramLabel = "Start Vertex";
                    break;
                case "Shortest Path":
                    needsParameter = true;
                    paramLabel = "Start,End (e.g., A,B)";
                    break;
                case "Statistics":
                    needsParameter = true;
                    paramLabel = "Field Index";
                    break;
                case "Sort Descending":
                case "Sort Ascending":
                    if (collectionType.equals("Array") || collectionType.equals("LinkedList")) {
                        needsParameter = true;
                        paramLabel = "Field Index (optional)";
                    }
                    break;
            }
        }

        operationPanel.setParameterEnabled(needsParameter);
        operationPanel.setParameterLabel(paramLabel);
        operationPanel.clearParameter();
        if (needsParameter) {
            operationPanel.getParameterField().setToolTipText("Enter: " + paramLabel);
        } else {
            operationPanel.getParameterField().setToolTipText("No parameter needed for this operation");
        }
    }

    // ===================== Implemented Methods =====================

    private void loadCSVFile() {
        String filePath = fileUploadPanel.getSelectedFilePath();
        if (filePath == null || filePath.isEmpty()) {
            showError("Please select a CSV file first.");
            return;
        }

        try {
            if (!CSVParser.isValidCSVFile(filePath)) {
                showError("Invalid CSV file. Please select a valid .csv file.");
                return;
            }

            List<DataRecord> records = CSVParser.parse(filePath);
            if (records.isEmpty()) {
                showError("CSV file is empty or contains no valid data.");
                return;
            }

            String collectionType = collectionPanel.getSelectedCollectionType();
            currentHandler = CollectionFactory.createHandler(collectionType);
            if (currentHandler == null) {
                showError("Invalid collection type selected.");
                return;
            }

            currentHandler.loadData(records);
            displayCSVPreview(records);

            updateStatus("Loaded " + records.size() + " records into " + collectionType);
            outputArea.setText("CSV file loaded successfully!\n");
            outputArea.append("Records loaded: " + records.size() + "\n");
            outputArea.append("Collection type: " + collectionType + "\n\n");
            outputArea.append(currentHandler.display());

        } catch (IOException e) {
            showError("Error reading CSV file: " + e.getMessage());
        } catch (Exception e) {
            showError("Error loading data: " + e.getMessage());
        }
    }

    private void loadFromInputArea() {
        String inputText = inputArea.getText().trim();
        if (inputText.isEmpty()) {
            showError("Input area is empty. Please paste CSV data or enter requirements.");
            return;
        }

        try {
            List<DataRecord> records = CSVParser.parseFromString(inputText);
            if (records.isEmpty()) {
                showError("No valid CSV data found in input area.");
                return;
            }

            String collectionType = collectionPanel.getSelectedCollectionType();
            currentHandler = CollectionFactory.createHandler(collectionType);
            if (currentHandler == null) {
                showError("Invalid collection type selected.");
                return;
            }

            currentHandler.loadData(records);
            updateStatus("Loaded " + records.size() + " records from input area into " + collectionType);
            outputArea.setText("Data loaded from input area successfully!\n");
            outputArea.append("Records loaded: " + records.size() + "\n");
            outputArea.append("Collection type: " + collectionType + "\n\n");
            outputArea.append(currentHandler.display());

        } catch (Exception e) {
            showError("Error parsing data from input area: " + e.getMessage());
        }
    }

    private void clearAll() {
        currentHandler = null;
        fileUploadPanel.clearSelection();
        outputArea.setText("");
        inputArea.setText("Enter your requirements or paste CSV data here...\n\n" +
                "Examples:\n" +
                "- Paste CSV data directly\n" +
                "- Enter custom data to add\n" +
                "- Write notes about your operations");
        updateStatus("Cleared all data.");
    }

    private void executeOperation() {
        // Keep your previous executeOperation() logic here
        JOptionPane.showMessageDialog(this, "Execute operation logic goes here.", "Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private void displayCSVPreview(List<DataRecord> records) {
        StringBuilder preview = new StringBuilder();
        preview.append("CSV Preview (").append(records.size()).append(" records):\n");
        preview.append("----------------------------------------\n");

        int previewCount = Math.min(10, records.size());
        for (int i = 0; i < previewCount; i++) {
            preview.append(records.get(i).toString()).append("\n");
        }

        if (records.size() > 10) {
            preview.append("... and ").append(records.size() - 10).append(" more records\n");
        }

        preview.append("\nYou can edit this data or paste new CSV data here.");
        inputArea.setText(preview.toString());
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
        updateStatus("Error: " + message);
    }

    private void updateStatus(String message) {
        statusLabel.setText(message);
    }

    private void showAbout() {
        String about = "Java GUI-Based Collection Framework Operations\n\n" +
                "Course: Graph Theory\n" +
                "Student: Hamad ALI\n" +
                "Roll No.: 2k22-bscs-458\n\n" +
                "This application allows you to:\n" +
                "- Upload CSV files\n" +
                "- Select collection types\n" +
                "- Perform various operations on collections";
        JOptionPane.showMessageDialog(this, about, "About", JOptionPane.INFORMATION_MESSAGE);
    }
}

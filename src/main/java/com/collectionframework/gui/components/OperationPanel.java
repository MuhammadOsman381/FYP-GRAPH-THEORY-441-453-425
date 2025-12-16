package com.collectionframework.gui.components;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Modernized Panel for selecting and executing operations.
 */
public class OperationPanel extends JPanel {
    private JComboBox<String> operationCombo;
    private JButton executeButton;
    private JTextField parameterField;
    private JLabel parameterLabel;
    private JPanel paramPanel;

    public OperationPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.DARK_GRAY),
                "Operations", 0, 0, new Font("Segoe UI", Font.BOLD, 16), Color.BLUE));

        // Top panel for operation selection and execute button
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        topPanel.setOpaque(false);

        JLabel opLabel = new JLabel("Operation:");
        opLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        topPanel.add(opLabel);

        operationCombo = new JComboBox<>();
        operationCombo.setPreferredSize(new Dimension(220, 28));
        operationCombo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        topPanel.add(operationCombo);

        executeButton = new JButton("Execute");
        executeButton.setPreferredSize(new Dimension(120, 30));
        executeButton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        executeButton.setBackground(new Color(70, 130, 180));
        executeButton.setForeground(Color.WHITE);
        executeButton.setFocusPainted(false);
        executeButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        topPanel.add(executeButton);

        // Parameter panel
        paramPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        paramPanel.setOpaque(false);

        parameterLabel = new JLabel("Parameter:");
        parameterLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        paramPanel.add(parameterLabel);

        parameterField = new JTextField(20);
        parameterField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        parameterField.setEnabled(false);
        parameterField.setBackground(new Color(230, 230, 230));
        parameterField.setToolTipText("Enter parameter if required (field will be enabled automatically)");
        paramPanel.add(parameterField);

        // Combine panels
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        mainPanel.add(topPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(paramPanel);

        add(mainPanel, BorderLayout.CENTER);

        // Add dynamic highlight for parameter field
        operationCombo.addActionListener(e -> updateParameterField());
    }

    private void updateParameterField() {
        boolean requiresParam = parameterField.isEnabled();
        parameterField.setBackground(requiresParam ? Color.WHITE : new Color(230, 230, 230));
    }

    public void setOperations(String[] operations) {
        operationCombo.removeAllItems();
        for (String op : operations) {
            operationCombo.addItem(op);
        }
    }

    public String getSelectedOperation() {
        return (String) operationCombo.getSelectedItem();
    }

    public String getParameter() {
        return parameterField.getText().trim();
    }

    public void setParameterEnabled(boolean enabled) {
        parameterField.setEnabled(enabled);
        parameterLabel.setEnabled(enabled);
        parameterField.setBackground(enabled ? Color.WHITE : new Color(230, 230, 230));
    }

    public void setParameterLabel(String label) {
        parameterLabel.setText(label + ":");
    }

    public void addExecuteListener(ActionListener listener) {
        executeButton.addActionListener(listener);
    }

    public void addOperationChangeListener(ActionListener listener) {
        operationCombo.addActionListener(listener);
    }

    public void clearParameter() {
        parameterField.setText("");
    }

    public JTextField getParameterField() {
        return parameterField;
    }
}

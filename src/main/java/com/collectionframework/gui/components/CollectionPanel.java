package com.collectionframework.gui.components;

import javax.swing.*;
import java.awt.*;

/**
 * Colorful Panel for selecting collection type.
 */
public class CollectionPanel extends JPanel {
    private ButtonGroup buttonGroup;
    private JRadioButton stackRadio;
    private JRadioButton queueRadio;
    private JRadioButton linkedListRadio;
    private JRadioButton arrayRadio;
    private JRadioButton treeRadio;
    private JRadioButton graphRadio;

    public CollectionPanel() {
        setLayout(new BorderLayout());
        setBackground(new Color(245, 245, 245)); // Light gray background
        setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(Color.DARK_GRAY), 
                "Select Collection Type", 
                0, 0, new Font("Segoe UI", Font.BOLD, 14), Color.BLUE));

        JPanel radioPanel = new JPanel();
        radioPanel.setLayout(new GridLayout(3, 2, 10, 10)); // 3 rows, 2 cols, spacing
        radioPanel.setBackground(new Color(245, 245, 245)); // Match parent bg
        radioPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        buttonGroup = new ButtonGroup();

        stackRadio = createRadioButton("Stack", new Color(255, 230, 230));
        queueRadio = createRadioButton("Queue", new Color(230, 255, 230));
        linkedListRadio = createRadioButton("LinkedList", new Color(230, 230, 255));
        arrayRadio = createRadioButton("Array", new Color(255, 255, 230));
        treeRadio = createRadioButton("Tree", new Color(230, 255, 255));
        graphRadio = createRadioButton("Graph", new Color(255, 230, 255));

        // Default selection
        stackRadio.setSelected(true);
        highlightSelected(stackRadio);

        // Add radio buttons to panel
        radioPanel.add(stackRadio);
        radioPanel.add(queueRadio);
        radioPanel.add(linkedListRadio);
        radioPanel.add(arrayRadio);
        radioPanel.add(treeRadio);
        radioPanel.add(graphRadio);

        // Add listener to update highlight
        JRadioButton[] radios = {stackRadio, queueRadio, linkedListRadio, arrayRadio, treeRadio, graphRadio};
        for (JRadioButton radio : radios) {
            radio.addActionListener(e -> highlightSelected(radio));
        }

        add(radioPanel, BorderLayout.CENTER);
    }

    private JRadioButton createRadioButton(String text, Color bgColor) {
        JRadioButton radio = new JRadioButton(text);
        radio.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        radio.setBackground(bgColor);
        radio.setHorizontalAlignment(SwingConstants.CENTER);
        buttonGroup.add(radio);
        return radio;
    }

    private void highlightSelected(JRadioButton selected) {
        for (AbstractButton button : java.util.Collections.list(buttonGroup.getElements())) {
            if (button == selected) {
                button.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2));
            } else {
                button.setBorder(null);
            }
        }
    }

    public String getSelectedCollectionType() {
        for (AbstractButton button : java.util.Collections.list(buttonGroup.getElements())) {
            if (button.isSelected()) return button.getText();
        }
        return "Stack";
    }

    public void setSelectedCollectionType(String type) {
        for (AbstractButton button : java.util.Collections.list(buttonGroup.getElements())) {
            if (button.getText().equalsIgnoreCase(type)) {
                button.setSelected(true);
                highlightSelected((JRadioButton) button);
                break;
            }
        }
    }
}

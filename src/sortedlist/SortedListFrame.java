package sortedlist;

import javax.swing.*;
import java.awt.*;

public class SortedListFrame extends JFrame {

    private SortedList sortedList;
    private JTextField inputField;
    private JTextField searchField;
    private JTextArea displayArea;

    public SortedListFrame() {
        sortedList = new SortedList();

        setTitle("Sorted List (Binary Search)");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        buildGUI();
        setVisible(true);
    }

    private void buildGUI() {

        inputField = new JTextField(10);
        searchField = new JTextField(10);
        displayArea = new JTextArea();
        displayArea.setEditable(false);

        JButton addButton = new JButton("Add");
        JButton searchButton = new JButton("Search");
        JButton quitButton = new JButton("Quit");

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Add:"));
        topPanel.add(inputField);
        topPanel.add(addButton);
        topPanel.add(new JLabel("Search:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(quitButton);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        addButton.addActionListener(e -> addItem());
        searchButton.addActionListener(e -> searchItem());
        quitButton.addActionListener(e -> System.exit(0));
    }

    private void addItem() {
        String value = inputField.getText().trim();
        if (!value.isEmpty()) {
            sortedList.add(value);
            displayArea.setText("Added: " + value + "\n\n" + sortedList);
            inputField.setText("");
        }
    }

    private void searchItem() {
        String target = searchField.getText().trim();
        if (!target.isEmpty()) {
            int result = sortedList.binarySearch(target);
            if (result >= 0) {
                displayArea.append("\nFound \"" + target + "\" at index " + result + "\n");
            } else {
                int insertPos = -(result + 1);
                displayArea.append("\n\"" + target + "\" not found. Would be inserted at index " + insertPos + "\n");
            }
        }
    }
}

package SortingVisualization;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
        private JComboBox<String> algorithmBox;
        private JSlider sizeSlider;
        private JSlider speedSlider;
        private JLabel sizeLabel;
        private JLabel speedLabel;
        private JLabel speedValueLabel;
        private JLabel statusLabel;
        private JButton generateButton;
        private JButton sortButton;
        private JButton resetButton;
        private SortingPanel sortingPanel;
        private SortingController controller;

        public MainFrame() {
                setTitle("Sorting Visualization");
                setSize(1100, 750);
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                setLocationRelativeTo(null);
                setLayout(new BorderLayout(10, 10));

                // Header
                JLabel title = new JLabel("Sorting Visualization", SwingConstants.CENTER);
                title.setFont(new Font("Arial", Font.BOLD, 32));
                title.setForeground(Color.WHITE);
                JPanel header = new JPanel();
                header.setBackground(new Color(35, 55, 80));
                header.add(title);
                add(header, BorderLayout.NORTH);

                // Control panel
                JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 15));
                controls.setBackground(new Color(245, 247, 250));

                // Algorithm selection
                algorithmBox = new JComboBox<>(new String[] { "Bubble Sort", "Selection Sort", "Insertion Sort",
                                "Quick Sort", "Merge Sort", "Heap Sort", "Shell Sort", "Counting Sort"
                });
                controls.add(new JLabel("Algorithm:"));
                controls.add(algorithmBox);

                // Array length slider
                sizeSlider = new JSlider(5, 50, 10);
                sizeLabel = new JLabel("10");
                sizeSlider.setPreferredSize(new Dimension(120, 40));
                controls.add(new JLabel("Length:"));
                controls.add(sizeSlider);
                controls.add(sizeLabel);

                // Speed slider
                speedSlider = new JSlider(1, 100, 50);
                speedLabel = new JLabel("Medium");
                speedValueLabel = new JLabel("50");
                speedSlider.setPreferredSize(new Dimension(120, 40));
                controls.add(new JLabel("Speed:"));
                controls.add(speedSlider);
                controls.add(speedValueLabel);
                controls.add(speedLabel);

                // Buttons
                generateButton = new JButton("Generate Array");
                sortButton = new JButton("Sort");
                resetButton = new JButton("Reset");
                generateButton.setBackground(new Color(20, 160, 80));
                generateButton.setForeground(Color.WHITE);
                sortButton.setBackground(new Color(30, 100, 220));
                sortButton.setForeground(Color.WHITE);
                resetButton.setBackground(new Color(220, 45, 45));
                resetButton.setForeground(Color.WHITE);
                controls.add(generateButton);
                controls.add(sortButton);
                controls.add(resetButton);

                // Sorting visualization panel
                sortingPanel = new SortingPanel();
                sortingPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));

                // Status label
                statusLabel = new JLabel("Status: Ready");
                statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
                JPanel bottomPanel = new JPanel();
                bottomPanel.add(statusLabel);

                // Main center panel
                JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
                centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
                centerPanel.add(controls, BorderLayout.NORTH);
                centerPanel.add(sortingPanel, BorderLayout.CENTER);
                centerPanel.add(bottomPanel, BorderLayout.SOUTH);
                add(centerPanel, BorderLayout.CENTER);

                // Create sorting controller
                controller = new SortingController(sortingPanel, statusLabel);

                // Generate initial array
                int[] array = ArrayGenerator.generateArray(10);
                sortingPanel.setArray(array);

                // Array length change event
                sizeSlider.addChangeListener(e -> {
                        int size = sizeSlider.getValue();
                        sizeLabel.setText(String.valueOf(size));
                });

                // Speed change event
                speedSlider.addChangeListener(e -> {
                        int speed = speedSlider.getValue();
                        speedValueLabel.setText(String.valueOf(speed));
                        if (speed < 30) {
                                speedLabel.setText("Slow");
                        } else if (speed < 70) {
                                speedLabel.setText("Medium");
                        } else {
                                speedLabel.setText("Fast");
                        }
                });

                // Generate Array button
                generateButton.addActionListener(e -> {
                        if (controller.isSorting()) {
                                return;
                        }
                        int size = sizeSlider.getValue();
                        int[] newArray = ArrayGenerator.generateArray(size);
                        sortingPanel.setArray(newArray);
                        statusLabel.setText("Status: New Array Generated");
                });

                // Sort button
                sortButton.addActionListener(e -> {
                        String algorithm = (String) algorithmBox.getSelectedItem();
                        int speed = speedSlider.getValue();
                        int delay = 501 - (speed * 5);
                        controller.startSorting(algorithm, delay);
                });

                // Reset button
                resetButton.addActionListener(e -> {
                        if (controller.isSorting()) {
                                controller.cancelSorting();
                        }
                        sortingPanel.resetArray();
                        statusLabel.setText("Status: Original Array Restored");
                });
        }
}

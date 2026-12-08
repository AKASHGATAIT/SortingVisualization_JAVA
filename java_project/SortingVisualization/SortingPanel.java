package SortingVisualization;

import javax.swing.*;
import java.awt.*;

public class SortingPanel extends JPanel {
    private int[] array = new int[0];
    private int[] originalArray = new int[0];
    private int firstIndex = -1;
    private int secondIndex = -1;
    private int comparisons = 0;
    private int swaps = 0;

    public SortingPanel() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(900, 450));

    }

    // Store array
    public void setArray(int[] newArray) {
        array = newArray.clone();
        originalArray = newArray.clone();
        firstIndex = -1;
        secondIndex = -1;
        comparisons = 0;
        swaps = 0;
        repaint();
    }

    // Update array during sorting
    public void updateArray(int[] newArray, int first,int second, boolean isSwap) {
        array = newArray.clone();
        firstIndex = first;
        secondIndex = second;
        comparisons++;
        if (isSwap) {
            swaps++;
        }
        repaint();
    }

    // Reset array
    public void resetArray() {
        array = originalArray.clone();
        firstIndex = -1;
        secondIndex = -1;
        comparisons = 0;
        swaps = 0;
        repaint();
    }

    // Remove highlights
    public void clearHighlights() {
        firstIndex = -1;
        secondIndex = -1;
        repaint();
    }

    // Return array
    public int[] getArray() {
        return array.clone();
    }

    public int getComparisons() {
        return comparisons;
    }

    public int getSwaps() {
        return swaps;
    }

    // Draw bars
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (array.length == 0) {
            return;
        }

        int width = getWidth();
        int height = getHeight();
        int barWidth = width / array.length;
        for (int i = 0; i < array.length; i++) {
            int barHeight = array[i] * (height - 80) / 100;
            int x = i * barWidth;
            int y = height - barHeight - 30;
            // Change color of comparing bars
            if (i == firstIndex || i == secondIndex) {
                g.setColor(Color.RED);
            } else {
                g.setColor(new Color(40, 125, 230));
            }

            // Draw bar
            g.fillRect(x + 3, y, Math.max(1, barWidth - 6), barHeight);

            // Draw number
            g.setColor(Color.BLACK);
            g.setFont(new Font("Arial", Font.BOLD, 13));
            String value = String.valueOf(array[i]);
            int textX = x + (barWidth - g.getFontMetrics().stringWidth(value)) / 2;
            g.drawString(value, textX, y - 5);
        }
    }
}

package SortingVisualization;

import javax.swing.*;
import SortingVisualization.algorithms.BubbleSort;
import SortingVisualization.algorithms.SelectionSort;
import SortingVisualization.algorithms.InsertionSort;
import SortingVisualization.algorithms.QuickSort;
import SortingVisualization.algorithms.MergeSort;
import SortingVisualization.algorithms.HeapSort;
import SortingVisualization.algorithms.ShellSort;
import SortingVisualization.algorithms.CountingSort;

public class SortingController {
    private SortingPanel panel;
    private JLabel statusLabel;
    private SwingWorker<Void, Void> worker;
    private boolean sorting = false;

    public SortingController(SortingPanel panel, JLabel statusLabel) {
        this.panel = panel;
        this.statusLabel = statusLabel;
    }

    public boolean isSorting() {
        return sorting;
    }

    public void startSorting(String algorithm, int delay) {
        if (sorting) {
            return;
        }
        int[] array = panel.getArray();
        if (array.length == 0) {
            return;
        }
        sorting = true;
        statusLabel.setText("Status: Sorting...");
        worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() {
                switch (algorithm) {
                    case "Bubble Sort":
                        BubbleSort.sort(array, (values, indexes) -> animate(values, indexes, delay));
                        break;
                    case "Selection Sort":
                        SelectionSort.sort(array, (values, indexes) -> animate(values, indexes, delay));
                        break;
                    case "Insertion Sort":
                        InsertionSort.sort(array, (values, indexes) -> animate(values, indexes, delay));
                        break;
                    case "Quick Sort":
                        QuickSort.sort(array, (values, first, second) -> animate(values, first, second, delay));
                        break;
                    case "Merge Sort":
                        MergeSort.sort(array, (values, first, second) -> animate(values, first, second, delay));
                        break;
                    case "Heap Sort":
                        HeapSort.sort(array, (values, first, second) -> animate(values, first, second, delay));
                        break;
                    case "Shell Sort":
                        ShellSort.sort(array, (values, first, second) -> animate(values, first, second, delay));
                        break;
                    case "Counting Sort":
                        CountingSort.sort(array, (values, first, second) -> animate(values, first, second, delay));
                        break;
                }
                return null;
            }

            @Override
            protected void done() {
                sorting = false;
                panel.clearHighlights();
                if (isCancelled()) {
                    statusLabel.setText("Status: Sorting Cancelled");
                    return;
                }
                statusLabel.setText("Status: Sorting Completed | Comparisons: " + panel.getComparisons() + " | Steps: "
                        + panel.getSwaps());
            }
        };
        worker.execute();
    }

    // For old sorting algorithms
    private void animate(int[] values, int[] indexes, int delay) {
        animate(values, indexes[0], indexes[1], delay);
    }

    // For new sorting algorithms
    private void animate(int[] values, int first, int second, int delay) {
        if (Thread.currentThread().isInterrupted()) {
            throw new RuntimeException("Sorting cancelled");
        }

        try {
            SwingUtilities.invokeAndWait(() -> {
                panel.updateArray(values, first, second, false);
            });
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void cancelSorting() {
        if (worker != null && !worker.isDone()) {
            worker.cancel(true);
            sorting = false;
            statusLabel.setText("Status: Sorting Cancelled");
        }
    }
}

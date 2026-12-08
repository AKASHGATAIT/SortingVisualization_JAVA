package SortingVisualization.algorithms;
import java.util.function.BiConsumer;

public class InsertionSort {
    public static void sort(int[] array,BiConsumer<int[], int[]> step) {
        int n = array.length;
        for (int i = 1; i < n; i++) {
            int key = array[i];
            int j = i - 1;
            while (j >= 0 && array[j] > key) {
                step.accept(array.clone(),new int[]{j, j + 1});
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = key;
            step.accept(array.clone(),new int[]{j + 1, i}
            );
        }
    }
}
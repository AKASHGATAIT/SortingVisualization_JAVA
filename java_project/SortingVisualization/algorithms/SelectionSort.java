package SortingVisualization.algorithms;
import java.util.function.BiConsumer;

public class SelectionSort {

    public static void sort(int[] array,BiConsumer<int[], int[]> step) {

        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                step.accept(array.clone(),new int[]{minIndex, j});
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
                step.accept(array.clone(),new int[]{i, minIndex}
                );
            }
        }
    }
}
package SortingVisualization.algorithms;
import java.util.function.BiConsumer;

public class BubbleSort {
    public static void sort(int[] array,BiConsumer<int[], int[]> step) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                step.accept(array.clone(), new int[]{j, j + 1});
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    step.accept(array.clone(),new int[]{j, j + 1});
                }
            }
        }
    }
}

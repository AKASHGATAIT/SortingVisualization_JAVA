package SortingVisualization.algorithms;

public class ShellSort {
    public static void sort(int[] array, SortStepListener listener) {
        int n = array.length;
        for (int gap = n / 2; gap > 0; gap = gap / 2) {
            for (int i = gap; i < n; i++) {
                int temp = array[i];
                int j = i;
                while (j >= gap) {
                    listener.onStep(array.clone(), j - gap, j);
                    if (array[j - gap] > temp) {
                        array[j] = array[j - gap];
                        listener.onStep(array.clone(), j - gap, j);
                        j = j - gap;
                    } else {
                        break;
                    }
                }
                array[j] = temp;
                listener.onStep(array.clone(), j, i);
            }
        }
    }
}
package SortingVisualization.algorithms;

public class CountingSort {
    public static void sort(int[] array, SortStepListener listener) {
        if (array.length == 0) {
            return;
        }
        int min = array[0];
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
            if (array[i] > max) {
                max = array[i];
            }
        }

        int range = max - min + 1;
        int[] count = new int[range];
        for (int i = 0; i < array.length; i++) {
            count[array[i] - min]++;
            listener.onStep(array.clone(), i, i);
        }

        int index = 0;
        for (int i = 0; i < range; i++) {
            while (count[i] > 0) {
                array[index] = i + min;
                listener.onStep(array.clone(), index, index);
                index++;
                count[i]--;
            }
        }
    }
}

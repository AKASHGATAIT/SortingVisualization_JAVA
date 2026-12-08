package SortingVisualization.algorithms;

public class QuickSort {
    public static void sort(int[] array, SortStepListener listener) {
        quickSort(array, 0, array.length - 1, listener);

    }

    private static void quickSort(int[] array,int low,int high,SortStepListener listener) {
        if (low < high) {
            int pivotIndex = partition(array, low, high, listener);
            quickSort(array, low, pivotIndex - 1, listener);
            quickSort(array, pivotIndex + 1, high, listener);
        }
    }

    private static int partition(int[] array,int low,int high,SortStepListener listener) {
        int pivot = array[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            listener.onStep(array.clone(), j, high);
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
                listener.onStep(array.clone(), i, j);
            }
        }

        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        listener.onStep(array.clone(), i + 1, high);
        return i + 1;
    }
}
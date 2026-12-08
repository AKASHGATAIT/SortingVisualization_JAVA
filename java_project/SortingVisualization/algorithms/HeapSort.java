package SortingVisualization.algorithms;

public class HeapSort {
    public static void sort(int[] array, SortStepListener listener) {
        int n = array.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(array, n, i, listener);
        }
        for (int i = n - 1; i > 0; i--) {
            int temp = array[0];
            array[0] = array[i];
            array[i] = temp;
            listener.onStep(array.clone(), 0, i);
            heapify(array, i, 0, listener);
        }
    }

    private static void heapify(int[] array,int n,int root,SortStepListener listener) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;
        if (left < n) {
            listener.onStep(array.clone(), root, left);
            if (array[left] > array[largest]) {
                largest = left;
            }
        }

        if (right < n) {
            listener.onStep(array.clone(), root, right);
            if (array[right] > array[largest]) {
                largest = right;
            }
        }

        if (largest != root) {
            int temp = array[root];
            array[root] = array[largest];
            array[largest] = temp;
            listener.onStep(array.clone(), root, largest);
            heapify(array, n, largest, listener);
        }
    }
}

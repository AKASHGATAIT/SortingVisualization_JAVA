package SortingVisualization.algorithms;

public class MergeSort {
    public static void sort(int[] array, SortStepListener listener) {
        mergeSort(array, 0, array.length - 1, listener);
    }

    private static void mergeSort(int[] array,int left,int right,SortStepListener listener) {
        if (left < right) {
            int middle = (left + right) / 2;
            mergeSort(array, left, middle, listener);
            mergeSort(array, middle + 1, right, listener);
            merge(array, left, middle, right, listener);
        }
    }

    private static void merge(int[] array,int left,int middle,int right,SortStepListener listener) {
        int n1 = middle - left + 1;
        int n2 = right - middle;
        int[] leftArray = new int[n1];
        int[] rightArray = new int[n2];
        for (int i = 0; i < n1; i++) {
            leftArray[i] = array[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightArray[j] = array[middle + 1 + j];
        }
        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {
            listener.onStep(array.clone(), left + i, middle + 1 + j);
            if (leftArray[i] <= rightArray[j]) {
                array[k] = leftArray[i];
                i++;
            } else {
                array[k] = rightArray[j];
                j++;
            }
            listener.onStep(array.clone(), k, k);
            k++;
        }

        while (i < n1) {
            array[k] = leftArray[i];
            listener.onStep(array.clone(), k, k);
            i++;
            k++;
        }

        while (j < n2) {
            array[k] = rightArray[j];
            listener.onStep(array.clone(), k, k);
            j++;
            k++;
        }
    }
}
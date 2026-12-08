package SortingVisualization;
import java.util.Random;

public class ArrayGenerator {
    public static int[] generateArray(int size) {
        Random random = new Random();
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(90) + 10;
        }
        return array;
    }
}

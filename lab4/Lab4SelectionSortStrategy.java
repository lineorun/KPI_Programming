/**
 * Lab 04, Selection sort
 * Variant 11 (byte[], ascending)
 * @author Oleksandr Diatel
 */
public class Lab4SelectionSortStrategy implements Lab4SortStrategy {

    public void sort(byte[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            byte temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
}

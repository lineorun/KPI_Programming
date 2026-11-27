/**
 * Lab 04, Insertion sort
 * Variant 11 (byte[], ascending)
 * @author Oleksandr Diatel
 */
public class Lab4InsertionSortStrategy implements Lab4SortStrategy {

    public void sort(byte[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        for (int i = 1; i < arr.length; i++) {
            byte key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }
}

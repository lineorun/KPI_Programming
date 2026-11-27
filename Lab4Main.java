import java.util.Arrays;

/**
 * Lab 04, Main class
 * Variant 11 (byte[], ascending)
 * @author Oleksandr Diatel
 */
public class Lab4Main {

    public static void main(String[] args) {
        Lab4SortStrategy strategy = new Lab4SelectionSortStrategy();
        printResults(strategy, new byte[]{5, 2, 8, 1, 3});
        printResults(strategy, new byte[]{1, 2, 3, 4});
        printResults(strategy, new byte[]{9, 4, 1});
        printResults(strategy, new byte[]{});
        printResults(strategy, null);

        strategy = new Lab4InsertionSortStrategy();
        printResults(strategy, new byte[]{5, 2, 8, 1, 3});
        printResults(strategy, new byte[]{1, 2, 3, 4});
        printResults(strategy, new byte[]{9, 4, 1});
        printResults(strategy, new byte[]{});
        printResults(strategy, null);
    }

    static void printResults(Lab4SortStrategy strategy, byte[] arr) {
        System.out.print("Array: " + Arrays.toString(arr) + " -> Result: ");
        try {
            if (arr != null) {
                byte[] copy = Arrays.copyOf(arr, arr.length);
                strategy.sort(copy);
                System.out.println(Arrays.toString(copy));
            } else {
                strategy.sort(null);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}

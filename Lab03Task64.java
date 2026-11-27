/**
 * Lab 03, Task 3 (64)
 * Variant 11
 * @author Oleksandr Diatel
 */
public class Lab03Task64 {

    public static void main(String[] args) {
        printResults(new int[]{-4, 0, 7, -1, 3});
        printResults(new int[]{});
        printResults(null);
    }

    public static int[] transformArray(int[] array) {
        if (array == null) {
            throw new NullPointerException("Array cannot be null");
        }

        int[] result = new int[array.length];

        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) {
                result[i] = array[i] * -1;
            } else if (array[i] > 0) {
                result[i] = array[i] - 3;
            } else {
                result[i] = -2;
            }
        }

        return result;
    }

    public static void printResults(int[] array) {
        System.out.print("Array: " + java.util.Arrays.toString(array) + " -> Result: ");
        try {
            System.out.println(java.util.Arrays.toString(transformArray(array)));
        } catch (Exception e) {
            System.out.println("EXCEPTION! " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}

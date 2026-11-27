/**
 * Lab 03, Task 1 (11)
 * Variant 11
 * @author Oleksandr Diatel
 */
public class lab03task11 {

    public static void main(String[] args) {
        printResults(new double[]{3.5, 1.2, -5.0, 10.4, 0.0});
        printResults(new double[]{-7.0});
        printResults(new double[]{4.2, 4.2});
        printResults(null);
        printResults(new double[]{});
    }

    public static double sumMinMax(double[] array) {
        if (array == null) {
            throw new NullPointerException("Array cannot be null");
        }
        if (array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        double min = array[0];
        double max = array[0];

        for (int i = 1; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
            if (array[i] > max) {
                max = array[i];
            }
        }

        return min + max;
    }

    public static void printResults(double[] array) {
        System.out.print("Array: " + java.util.Arrays.toString(array) + " -> Result: ");
        try {
            System.out.println(sumMinMax(array));
        } catch (Exception e) {
            System.out.println("EXCEPTION! " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}

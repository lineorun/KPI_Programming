/**
 * Lab 03, Task 2 (41)
 * Variant 11
 * @author Oleksandr Diatel
 */
public class lab03task41 {

    public static void main(String[] args) {
        printResults(new double[]{10.0, 20.0, 5.0, 15.0});
        printResults(new double[]{2.0, 8.0});
        printResults(null);
    }

    public static double averageMaxAndThird(double[] array) {
        if (array == null) {
            throw new NullPointerException("Array cannot be null");
        }
        if (array.length < 3) {
            throw new IllegalArgumentException("Array must contain at least 3 elements");
        }

        double max = array[0];

        for (double val : array) {
            if (val > max) {
                max = val;
            }
        }

        double thirdElement = array[2];
        return (max + thirdElement) / 2.0;
    }

    public static void printResults(double[] array) {
        System.out.print("Array: " + java.util.Arrays.toString(array) + " -> Result: ");
        try {
            System.out.println(averageMaxAndThird(array));
        } catch (Exception e) {
            System.out.println("EXCEPTION! " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}

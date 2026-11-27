/**
 * Lab 03, Task 4 (5)
 * Variant 11
 * @author Oleksandr Diatel
 */
public class Lab03Task5 {

    public static void main(String[] args) {
        printResults(new int[][]{
            {1, 2, 3},
            {4, 5, 6}
        });
        printResults(new int[][]{
            {1, 2},
            {3, 4},
            {5, 6}
        });
        printResults(new int[][]{
            {1, 2},
            {3}
        });
        printResults(new int[][]{});
        printResults(null);
    }

    public static void clearNE(int[][] matrix) {
        if (matrix == null) {
            throw new NullPointerException("Matrix cannot be null");
        }
        if (matrix.length == 0) {
            throw new IllegalArgumentException("Matrix cannot be empty");
        }
        if (matrix[0] == null || matrix[0].length == 0) {
            throw new IllegalArgumentException("Matrix rows cannot be null or empty");
        }

        int cols = matrix[0].length;
        for (int i = 1; i < matrix.length; i++) {
            if (matrix[i] == null || matrix[i].length != cols) {
                throw new IllegalArgumentException("Matrix must be rectangular");
            }
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < cols; j++) {
                if (j >= i) {
                    matrix[i][j] = 0;
                }
            }
        }
    }

    public static void printResults(int[][] matrix) {
        System.out.print("Matrix: " + java.util.Arrays.deepToString(matrix) + " -> Result: ");
        try {
            clearNE(matrix);
            System.out.println(java.util.Arrays.deepToString(matrix));
        } catch (Exception e) {
            System.out.println("EXCEPTION! " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}

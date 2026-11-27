/**
 * Lab 03, Task 5 (7)
 * Variant 11
 * @author Oleksandr Diatel
 */
public class Lab03Task7 {

    public static void main(String[] args) {
        printResults(new int[][]{
            {1, 2, 3},
            {4, 5, 6}
        });
        printResults(new int[][]{
            {10, 20, 30}
        });
        printResults(new int[][]{
            {1, 2},
            {3}
        });
        printResults(new int[][]{});
        printResults(null);
    }

    public static int[][] getTransposed(int[][] matrix) {
        if (matrix == null) {
            throw new NullPointerException("Matrix cannot be null");
        }
        if (matrix.length == 0) {
            throw new IllegalArgumentException("Matrix cannot be empty");
        }
        if (matrix[0] == null || matrix[0].length == 0) {
            throw new IllegalArgumentException("Matrix rows cannot be null or empty");
        }

        int rows = matrix.length;
        int cols = matrix[0].length;
        for (int i = 1; i < rows; i++) {
            if (matrix[i] == null || matrix[i].length != cols) {
                throw new IllegalArgumentException("Matrix must be rectangular");
            }
        }

        int[][] transposed = new int[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }

        return transposed;
    }

    public static void printResults(int[][] matrix) {
        System.out.print("Matrix: " + java.util.Arrays.deepToString(matrix) + " -> Result: ");
        try {
            System.out.println(java.util.Arrays.deepToString(getTransposed(matrix)));
        } catch (Exception e) {
            System.out.println("EXCEPTION! " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}

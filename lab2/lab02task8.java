/**
 * Lab 02, Task 8
 * variant 11
 * @author Oleksandr Diatel
 */
public class lab02task8 {

    public static void main(String[] args) {
        printResults(2.0, 5, 1);
        printResults(4.0, 5, 2);
        printResults(0.0, 5, 1);
        printResults(-1.0, 5, 2);
        printResults(2.0, 0, 1);
        printResults(2.0, 5, 0);
    }

    public static double calculateFunction(double t, int n, int l) {
        if (t <= 0 || n <= 0 || l <= 0) {
            throw new IllegalArgumentException("Invalid arguments: t = " + t + ", n = " + n + ", l = " + l);
        }

        double term;
        if (l % 2 != 0) {
            term = (1.0 / t) * l;
        } else {
            term = (1.0 / Math.sqrt(t)) * l;
        }

        double sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += term;
        }
        return sum;
    }

    static void printResults(double t, int n, int l) {
        System.out.print("t:" + t + " n:" + n + " l:" + l + " result:");
        try {
            System.out.println(calculateFunction(t, n, l));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}

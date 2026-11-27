/**
 * Lab 02, Task 1
 * variant 11
 * @author Oleksandr Diatel
 */
public class lab02task1 {

    public static void main(String[] args) {
        printResults(10, 2.0);
        printResults(30, 1.5);
        printResults(0, 2.0);
        printResults(35, 2.0);
        printResults(10, -1.0);
    }

    public static double sumSeries(int k, double m) {
        if (k <= 0 || k > 30 || m < 0) {
            throw new IllegalArgumentException("Invalid arguments: k = " + k + ", m = " + m);
        }

        double sum = 0;
        for (int i = 1; i <= k; i++) {
            sum += Math.sqrt(m * (1.0 / i)) * Math.sin(m * i);
        }
        return sum;
    }

    static void printResults(int k, double m) {
        System.out.print("k:" + k + " m:" + m + " result:");
        try {
            System.out.println(sumSeries(k, m));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}

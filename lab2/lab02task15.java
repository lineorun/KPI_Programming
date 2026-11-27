/**
 * Lab 02, Task 15
 * variant 11
 * @author Oleksandr Diatel
 */
public class lab02task15 {

    public static void main(String[] args) {
        printResults(0.01);
        printResults(0.0001);
        printResults(0.000001);
        printResults(0.0);
        printResults(-0.05);
        printResults(Double.NaN);
    }

    public static double calculateInfiniteSum(double eps) {
        if (Double.isNaN(eps) || eps <= 0) {
            throw new IllegalArgumentException("param eps = " + eps);
        }

        double sum = 0;
        int i = 1;
        double term;

        do {
            term = Math.pow(-1, i + 1) / (i * (i + 1.0) * (i + 2.0));
            if (Math.abs(term) >= eps) {
                sum += term;
            }
            i++;
        } while (Math.abs(term) >= eps);

        return sum;
    }

    static void printResults(double eps) {
        System.out.print("eps:" + eps + " result:");
        try {
            System.out.println(calculateInfiniteSum(eps));
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}

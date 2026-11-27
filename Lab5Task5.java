/**
 * Lab 05, Task 5
 * Variant 11 (binaryStringToInt)
 * @author Oleksandr Diatel
 */
public class Lab5Task5 {

    public static void main(String[] args) {
        printResult("10101");
        printResult("0");
        printResult("11111111");
        printResult("");
        printResult("10201");
        printResult("abc");
        printResult(null);
    }

    public static int binaryStringToInt(String s) {
        if (s == null) {
            throw new IllegalArgumentException("String cannot be null");
        }
        if (s.length() == 0) {
            throw new IllegalArgumentException("String cannot be empty");
        }

        int result = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != '0' && ch != '1') {
                throw new IllegalArgumentException("Invalid binary character: " + ch);
            }
            result = result * 2 + (ch - '0');
        }
        return result;
    }

    static void printResult(String s) {
        System.out.print("Input: " + s + " -> Result: ");
        try {
            int value = binaryStringToInt(s);
            System.out.println(value);
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}

/**
 * Lab 05, Task 7
 * Variant 11 (count words a-z, A-Z)
 * @author Oleksandr Diatel
 */
public class Lab5Task7 {

    public static void main(String[] args) {
        printResult("The user with the nickname koala757677 this month left 3 times more comments than the user with the nickname croco181dile181920 4 months ago");
        printResult("Hello world test");
        printResult("123 koala757677 456");
        printResult("");
        printResult(null);
    }

    public static int countWords(String text) {
        if (text == null) {
            throw new IllegalArgumentException("String cannot be null");
        }

        int count = 0;
        String[] parts = text.split(" ");

        for (int i = 0; i < parts.length; i++) {
            String token = parts[i];
            if (token.length() > 0 && isPureWord(token)) {
                count++;
            }
        }
        return count;
    }

    static boolean isPureWord(String token) {
        for (int i = 0; i < token.length(); i++) {
            char ch = token.charAt(i);
            boolean isLetter = (ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z');
            if (!isLetter) {
                return false;
            }
        }
        return true;
    }

    static void printResult(String text) {
        System.out.print("Text: " + text + " -> Result: ");
        try {
            int count = countWords(text);
            System.out.println(count);
        } catch (IllegalArgumentException e) {
            System.out.println("EXCEPTION! " + e.getMessage());
        }
    }
}

/**
 * Lab 09
 * Variant 11 (Task 5)
 * @author Oleksandr Diatel
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Lab9Task5 {

    public static void main(String[] args) {
        String sampleFile = "text_sample.txt";
        String emptyFile = "empty_sample.txt";

        try {
            createSampleFile(sampleFile, "Hello world from KPI\nJava   streams   test\n  one more ");
            createSampleFile(emptyFile, "   \n  \n");

            System.out.println("File: " + sampleFile);
            System.out.println("Words count: " + numberOfWords(sampleFile));
            System.out.println("Empty file words count: " + numberOfWords(emptyFile));
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }

        try {
            numberOfWords(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Null filename -> EXCEPTION! " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }

        try {
            numberOfWords("no_such_file.txt");
        } catch (IOException e) {
            System.out.println("Missing file -> EXCEPTION! " + e.getMessage());
        }
    }

    public static long numberOfWords(String filename) throws IOException {
        if (filename == null) {
            throw new IllegalArgumentException("Filename is null");
        }
        if (filename.isEmpty()) {
            throw new IllegalArgumentException("Filename is empty");
        }

        File file = new File(filename);
        if (!file.exists() || !file.isFile()) {
            throw new FileNotFoundException("File not found: " + filename);
        }

        long words = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                for (int i = 0; i < parts.length; i++) {
                    if (!parts[i].isEmpty()) {
                        words++;
                    }
                }
            }
        }
        return words;
    }

    private static void createSampleFile(String filename, String content) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(content);
        }
    }
}

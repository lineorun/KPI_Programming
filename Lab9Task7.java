/**
 * Lab 09
 * Variant 11 (Task 7)
 * @author Oleksandr Diatel
 */import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Lab9Task7 {

    public static void main(String[] args) {
        String sampleFile = "binary_sample.bin";
        String emptyFile = "empty_binary.bin";

        try {
            byte[] data = new byte[] { 0x10, 0x25, 0x40, 0x20 };
            createBinaryFile(sampleFile, data);
            createBinaryFile(emptyFile, new byte[0]);

            System.out.println("File: " + sampleFile);
            System.out.println("Checksum (XOR): " + checkSum(sampleFile));
            System.out.println("Empty file checksum: " + checkSum(emptyFile));
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }

        try {
            checkSum("");
        } catch (IllegalArgumentException e) {
            System.out.println("Empty filename -> EXCEPTION! " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }

        try {
            checkSum("no_such_file.bin");
        } catch (IOException e) {
            System.out.println("Missing file -> EXCEPTION! " + e.getMessage());
        }
    }

    public static byte checkSum(String filename) throws IOException {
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

        byte sum = 0;
        byte[] buffer = new byte[4096];

        try (FileInputStream in = new FileInputStream(file)) {
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                for (int i = 0; i < bytesRead; i++) {
                    sum = (byte) (sum ^ buffer[i]);
                }
            }
        }
        return sum;
    }

    private static void createBinaryFile(String filename, byte[] data) throws IOException {
        try (FileOutputStream out = new FileOutputStream(filename)) {
            out.write(data);
        }
    }
}

import java.io.*;

public class CompareBinaryFiles {

    public static void main(String[] args) {

        // Specify file names (Assume files exist)
        String file1 = "file1.dat";
        String file2 = "file2.dat";

        try {
            FileInputStream fis1 = new FileInputStream(file1);
            FileInputStream fis2 = new FileInputStream(file2);

            int byte1, byte2;
            int position = 1;   // byte position starts from 1
            boolean isEqual = true;

            while ((byte1 = fis1.read()) != -1 &&
                    (byte2 = fis2.read()) != -1) {

                if (byte1 != byte2) {
                    isEqual = false;
                    System.out.println("Two files are not equal.");
                    System.out.println("First difference at byte position: " + position);
                    break;
                }

                position++;
            }

            // Check if one file is longer
            if (isEqual && (fis1.read() != -1 || fis2.read() != -1)) {
                isEqual = false;
                System.out.println("Two files are not equal.");
                System.out.println("Files differ in length.");
            }

            if (isEqual) {
                System.out.println("Two files are equal.");
            }

            fis1.close();
            fis2.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

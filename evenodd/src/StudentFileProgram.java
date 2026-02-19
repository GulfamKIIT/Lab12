import java.io.*;
import java.util.Scanner;

public class StudentFileProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Taking student input
            System.out.print("Enter Roll No: ");
            int rollNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter existing file name (with .txt): ");
            String fileName = sc.nextLine();

            // Writing into file
            FileWriter fw = new FileWriter(fileName, true); // true for append mode
            fw.write("Roll No: " + rollNo + "\n");
            fw.write("Name: " + name + "\n");
            fw.write("Subject: " + subject + "\n");
            fw.write("Marks: " + marks + "\n");
            fw.write("-------------------------\n");
            fw.close();

            System.out.println("\nData written successfully!\n");

            // Reading from file
            FileReader fr = new FileReader(fileName);
            BufferedReader br = new BufferedReader(fr);

            String line;
            System.out.println("File Content:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();
            fr.close();

        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }

        sc.close();
    }
}

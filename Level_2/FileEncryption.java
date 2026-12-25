
package Level_2;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class FileEncryption {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== FILE ENCRYPTION AND DECRYPTION =====");

        System.out.println("1. Encrypt File");
        System.out.println("2. Decrypt File");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid choice.");
            sc.close();
            return;
        }

        System.out.print("Enter input file path: ");
        String inputPath = sc.nextLine();

        File inputFile = new File(inputPath);

        if (!inputFile.exists() || !inputFile.isFile()) {
            System.out.println("File not found.");
            sc.close();
            return;
        }

        System.out.print("Enter output file path: ");
        String outputPath = sc.nextLine();

        Path output = Path.of(outputPath);

        if (inputFile.toPath().toAbsolutePath().normalize()
                .equals(output.toAbsolutePath().normalize())) {
            System.out.println("Output file must be different from the input file.");
            sc.close();
            return;
        }

        try {

            String content = Files.readString(inputFile.toPath());
            StringBuilder result = new StringBuilder();

            for (int i = 0; i < content.length(); i++) {

                char ch = content.charAt(i);

                if (choice == 1) {
                    result.append((char) (ch + 3));
                } else {
                    result.append((char) (ch - 3));
                }
            }

            Files.writeString(output, result.toString());

            if (choice == 1) {
                System.out.println("File encrypted successfully.");
            } else {
                System.out.println("File decrypted successfully.");
            }

            System.out.println("Output saved at: " + output.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}

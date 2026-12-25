
package level_1;

import java.util.Scanner;
import java.util.Random;

public class RandomPasswordGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numbers = "0123456789";
        String special = "!@#$%^&*()-_+=<>?";

        String characters = "";

        System.out.println("===== RANDOM PASSWORD GENERATOR =====");

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        if (length <= 0) {
            System.out.println("Password length must be greater than zero.");
            sc.close();
            return;
        }

        System.out.print("Include lowercase letters? (yes/no): ");
        String useLower = sc.next();

        System.out.print("Include uppercase letters? (yes/no): ");
        String useUpper = sc.next();

        System.out.print("Include numbers? (yes/no): ");
        String useNumbers = sc.next();

        System.out.print("Include special characters? (yes/no): ");
        String useSpecial = sc.next();

        if (useLower.equalsIgnoreCase("yes")) {
            characters += lowercase;
        }

        if (useUpper.equalsIgnoreCase("yes")) {
            characters += uppercase;
        }

        if (useNumbers.equalsIgnoreCase("yes")) {
            characters += numbers;
        }

        if (useSpecial.equalsIgnoreCase("yes")) {
            characters += special;
        }

        if (characters.isEmpty()) {
            System.out.println("Please select at least one character type.");
            sc.close();
            return;
        }

        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password.append(characters.charAt(index));
        }

        System.out.println("\nGenerated Password: " + password);

        sc.close();
    }
}

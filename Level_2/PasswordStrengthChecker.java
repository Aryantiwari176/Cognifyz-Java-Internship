package Level_2;

import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== PASSWORD STRENGTH CHECKER =====");

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {

            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(ch)) {
                hasLowercase = true;
            } else if (Character.isDigit(ch)) {
                hasNumber = true;
            } else {
                hasSpecial = true;
            }
        }

        int score = 0;

        if (password.length() >= 8) {
            score++;
        }

        if (hasUppercase) {
            score++;
        }

        if (hasLowercase) {
            score++;
        }

        if (hasNumber) {
            score++;
        }

        if (hasSpecial) {
            score++;
        }

        System.out.println("\n===== PASSWORD ANALYSIS =====");

        System.out.println("Length at least 8: " + (password.length() >= 8 ? "Yes" : "No"));
        System.out.println("Uppercase letter: " + (hasUppercase ? "Yes" : "No"));
        System.out.println("Lowercase letter: " + (hasLowercase ? "Yes" : "No"));
        System.out.println("Number: " + (hasNumber ? "Yes" : "No"));
        System.out.println("Special character: " + (hasSpecial ? "Yes" : "No"));

        System.out.print("\nPassword Strength: ");

        if (score == 5) {
            System.out.println("Very Strong");
        } else if (score >= 4) {
            System.out.println("Strong");
        } else if (score >= 3) {
            System.out.println("Medium");
        } else {
            System.out.println("Weak");
        }

        sc.close();
    }
}

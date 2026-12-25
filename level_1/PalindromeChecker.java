
package level_1;

import java.util.Scanner;

public class PalindromeChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== PALINDROME CHECKER =====");

        
        System.out.print("Enter a word or sentence: ");
        String input = sc.nextLine();

        
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        
        if (cleaned.isEmpty()) {
            System.out.println("Please enter a valid word or sentence.");
        } else {

            
            String reversed = new StringBuilder(cleaned).reverse().toString();


            if (cleaned.equals(reversed)) {
                System.out.println("Result: It is a Palindrome.");
            } else {
                System.out.println("Result: It is NOT a Palindrome.");
            }
        }

        sc.close();
    }
}

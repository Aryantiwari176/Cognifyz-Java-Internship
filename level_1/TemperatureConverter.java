
package level_1;

import java.util.Scanner;

public class TemperatureConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      TEMPERATURE CONVERTER");
        System.out.println("=================================");

        System.out.println("Select the conversion you want:");
        System.out.println();

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("   (Convert temperature from °C to °F)");

        System.out.println();

        System.out.println("2. Fahrenheit to Celsius");
        System.out.println("   (Convert temperature from °F to °C)");

        System.out.println();

        System.out.print("Enter your choice (1 or 2): ");
        int choice = sc.nextInt();

        System.out.println();

        if (choice == 1) {

            System.out.print("Enter temperature in Celsius (°C): ");
            double celsius = sc.nextDouble();

            double fahrenheit = (celsius * 9 / 5) + 32;

            System.out.printf("Temperature in Fahrenheit: %.2f °F%n", fahrenheit);

        } 
        else if (choice == 2) {

            System.out.print("Enter temperature in Fahrenheit (°F): ");
            double fahrenheit = sc.nextDouble();

            double celsius = (fahrenheit - 32) * 5 / 9;

            System.out.printf("Temperature in Celsius: %.2f °C%n", celsius);

        } 
        else {

            System.out.println("Invalid choice!");
            System.out.println("Please select either 1 or 2.");

        }

        sc.close();
    }
}


package level_1;

import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE CALCULATOR =====");

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        if (subjects <= 0) {
            System.out.println("Please enter a valid number of subjects.");
            sc.close();
            return;
        }

        double[] marks = new double[subjects];
        double total = 0;

        for (int i = 0; i < subjects; i++) {

            System.out.print("Enter marks for subject " + (i + 1) + " (out of 100): ");
            marks[i] = sc.nextDouble();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks. Please enter marks between 0 and 100.");
                sc.close();
                return;
            }

            total += marks[i];
        }

        double average = total / subjects;

        String grade;

        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Total Marks: " + total + "/" + (subjects * 100));
        System.out.printf("Average Marks: %.2f%n", average);
        System.out.println("Final Grade: " + grade);

        sc.close();
    }
}

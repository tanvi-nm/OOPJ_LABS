// A student gets scholarship if: Percentage ≥ 75 OR Annual income < ₹2,50,000. Write a java program to retrieve 3 subject marks, find percentage and then evaluate particular student is eligible to scholarship or not.

import java.util.Scanner;

public class Program6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks of subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks of subject 3: ");
        int m3 = sc.nextInt();

        System.out.print("Enter annual family income: ");
        int income = sc.nextInt();

        double percentage = (m1 + m2 + m3) / 3.0;

        if (percentage >= 75 || income < 250000) {
            System.out.println("You are eligible for scholarship");
            System.out.printf("Your percentage: %.2f\n", precentage);
            System.out.println("Family income: " + income);
        }
        else {
            System.out.println("You are not eligible for scholarship");
        }
        sc.close();
    }
}

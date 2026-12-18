// Write a Java program to calculate a person's age using date of birth.[B]

import java.time.LocalDate;
import java.util.Scanner;

public class Program6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your birth day: ");
        int bDay = Integer.parseInt(sc.next());

        System.out.print("Enter your birth month: ");
        int bMonth = Integer.parseInt(sc.next());

        System.out.print("Enter your birth year: ");
        int bYear = Integer.parseInt(sc.next());

        LocalDate cDate = LocalDate.now();

        int cDay = cDate.getDayOfMonth();
        int cMonth = cDate.getMonthValue();
        int cYear = cDate.getYear();

        int age = cYear - bYear;
        if (cMonth <= bMonth && cDay < bDay) {
            age--;
        }

        System.out.println("Your age is: " + age);

        sc.close();
    }
}

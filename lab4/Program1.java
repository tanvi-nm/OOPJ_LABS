/*
The marks obtained by a student in 5 different subjects are input through the keyboard.
The student gets a division as per the following rules:
I. Percentage above or equals to 60-first division
II. Percentage between 50 to 59-second division
III. Percentage between 40 and 49-Third division
IV. Percentage less than 40-fail
Write a program to calculate the division obtained by the student.[A]
*/

import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks obtained in five subjects : ");
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();

        double percentage = (m1 + m2 + m3 + m4 + m5) / 5.0;

        String division;
        if (percentage >= 60) {
            division = "First Division";
        } else if (percentage >= 50) {
            division = "Second Division";
        } else if (percentage >= 40) {
            division = "Third Division";
        } else {
            division = "Fail";
        }

        System.out.printf("Percentage: %.2f\n", percentage);
        System.out.println(division);
        
        sc.close();
    }
}

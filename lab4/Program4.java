// Write a program to check whether a year is leap year or not.[A]

import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Enter any year : ");
        n = sc.nextInt();

        if (n%400==0 || (n%4==0 && n%100 != 0)) {
            System.out.println(n + " is a leap year");
        }
        else {
            System.out.println(n + " is not a leap year");
        }

        sc.close();
    }
}

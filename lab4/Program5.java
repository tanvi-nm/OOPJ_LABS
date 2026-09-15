package lab4;

import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int n;
        System.out.print("Enter any year : ");
        n = scanner.nextInt();

        if (n%400==0 || (n%4==0 && n%100 != 0)) {
            System.out.println(n + " is a leap year");
        }
        else {
            System.out.println(n + " is not a leap year");
        }

        scanner.close();
    }
}

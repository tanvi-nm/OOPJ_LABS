// Write a program to get 2 numbers from the user and print the sum of two numbers using
// command line and Scanner class.[A]

import java.util.Scanner;

public class Program4 {
    
    public static void main(String[] args) {
        
        // input two numbers & calculate sum using command line arguments
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);

        System.out.println(num1 + " + " + num2 + " = " + (num1+num2));




        //input two numbers & calculate sum using Scanner class
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter two numbers : ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println(a + " + " + b + " = " + (a+b));

        scanner.close();
    }
}

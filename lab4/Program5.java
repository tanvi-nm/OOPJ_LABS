// Write a program to find that given Number is palindrome or not. [B]

import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter any number : ");
        int n = scanner.nextInt();
        int temp = n;

        int rev = 0;
        while (temp != 0) {
            rev = rev*10 + temp%10;
            temp /= 10;
        }

        if (rev == n) {
            System.out.println(n + " is a palindrome number");
        }
        else {
            System.out.println(n + " is not a palindrome number");
        }

        scanner.close();
    }
}

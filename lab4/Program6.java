package lab4;

import java.util.Scanner;

public class Program6 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n,rev=0,temp;
        System.out.print("Enter any number : ");
        n = scanner.nextInt();

        temp = n;

        while (temp != 0) {
            rev = rev*10 + temp%10;
            temp /= 10;
        }

        if (rev == n) {
            System.out.println(n+ " is a palindrome number");
        }
        else {
            System.out.println(n + " is not a palindrome number");
        }

        scanner.close();
    }
}

package lab4;

import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.print("Enter any number : ");
        n = scanner.nextInt();

        Program2 num = new Program2();

        if (num.oddEven(n)) {
            System.out.println(n + " is an even number");
        }
        else {
            System.out.println(n + " is an odd number");
        }

        scanner.close();
    }
    public boolean oddEven(int n) {
        if (n % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}

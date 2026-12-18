// Write a Java program to demonstrate recursion by implementing Fibonacci series.[C]

import java.util.Scanner;

public class Program7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        Program7 p = new Program7();

        System.out.println("Fibonacci series upto " + n + " terms:");
        for (int i = 0; i < n; i++) {
            System.out.print(p.fibbo(i) + ", ");
        }

        sc.close();
    }

    public int fibbo(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        else {
            return fibbo(n - 2) + fibbo(n - 1);
        }
    }
}

// Write a java program to find that entered no is odd or even without using arithmetic operator.

import java.util.Scanner;

public class Program7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if ((n & 1) == 0) {
            System.out.println(n + " is an even number");
        }
        else {
            System.out.println(n + " is an odd number");
        }
        
        sc.close();
    }
}

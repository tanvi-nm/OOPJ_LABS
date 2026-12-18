// Write a program to print given array in reverse order.[A]

import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,n;

        System.out.print("Enter number of elements : ");
        n = sc.nextInt();

        int[] arr = new int[n];

        for (i=0; i<n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.println("Array elements in reverse order: ");
        for (i = (n - 1); i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
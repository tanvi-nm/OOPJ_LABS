// Write a Java program to copy all the elements of an array to another array and print both the array elements.[A]

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements : ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] newArr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            newArr[i] = arr[i];
        }

        System.out.println("Original Array elements: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println();

        System.out.println("Copied Array elements: ");
        for (int i = 0; i < n; i++) {
            System.out.print(newArr[i] + " ");
        }

        sc.close();
    }
}

// Write a program that creates and initializes a four integer element array. Calculate and display the sum and average of its values.[A]

import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[4];

        for (int i = 0; i < 4; i++) {
            System.out.print("Enter element " + (i+1) + ": ");
            arr[i] = sc.nextInt();
        }

        int sum = 0;
        for (int i = 0; i < 4; i++) {
            sum += arr[i];
        }

        double avg = sum / 4.0;

        System.out.println("Sum of elements entered is " + sum);
        System.out.println("Average of elements entered is " + avg);

        sc.close();
    }
}
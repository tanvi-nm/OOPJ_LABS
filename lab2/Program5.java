// Write a program that reads a number in meters, converts it to feet, and displays the
// result.[B]

import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        float n, f;

        System.out.print("Enter length in meters : ");
        n = scanner.nextFloat();

        f = n * 3.28f;

        System.out.println("Length in feets is " + f);

        scanner.close();
    }
}

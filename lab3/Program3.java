package lab3;

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int length,breadth;

        System.out.print("Enter length of rectangle : ");
        length = scanner.nextInt();

        System.out.print("Enter breadth of rectangle : ");
        breadth = scanner.nextInt();

        System.out.println("Area of rectangle is " + (length*breadth));

        scanner.close();
    }
}

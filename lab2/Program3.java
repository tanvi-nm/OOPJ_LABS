package lab2;

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {

        // input using command line argument
        System.out.println("Welcome to " + args[0] + " University! ✨");



        // input using Scanner class
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter university name : ");
        String s = scanner.nextLine();
        System.out.println("Welcome to " + s + " University! ✨");

        scanner.close();
        
    }
}

/*
Write a Java program to display your name, university name, department and semester.
Take input from user through [A]
i. Command Line Argument.
ii. java.util.Scanner class.
*/

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {

        // input using command line argument
        System.out.println("Hello, " + args[0]);
        System.out.println("University: " + args[1]);
        System.out.println("Department: " + args[2]);
        System.out.println("Semester: " + args[3]);


        // input using Scanner class
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.next();

        System.out.print("Enter your university: ");
        String university = sc.next();
        
        System.out.print("Enter department name: ");
        String dept = sc.next();
        

        System.out.print("Enter your semester: ");
        String sem = sc.next();
        
        System.out.println("Hello, " + name);
        System.out.println("University: " + university);
        System.out.println("Department: " + dept);
        System.out.println("Semester: " + sem);

        sc.close(); 
    }
}

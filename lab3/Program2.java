package lab3;

import java.util.Scanner;

public class Program2 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int a,b;
        char op;

        System.out.print("Enter first number : ");
        a = scanner.nextInt();

        scanner.nextLine();

        System.out.print("Enter operation to be performed : ");
        op = scanner.next().charAt(0);

        System.out.print("Enter second number : ");
        b = scanner.nextInt();

        switch (op) {
            case '+' : System.out.println((a + b));break;
            case '-' : System.out.println((a - b));break;
            case '*' : System.out.println((a * b));break;
            case '/' : 
            if (b != 0) {
                System.out.println(((float)a/b));
            }
            else {
               System.out.println("Cannot divide by 0"); 
            }
            break;
            default : System.out.println("Invalid operation entered");
        }
        scanner.close();
    }
}

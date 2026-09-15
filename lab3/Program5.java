package lab3;

import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int a,b,c, max;
        System.out.print("Enter three numbers : ");
        a = scanner.nextInt();
        b = scanner.nextInt();
        c = scanner.nextInt();

        if (a>b && a>c) {
            max = a;
        }
        else {
            if (b>c) {
                max = b;
            }
            else {
                max = c;
            }
        }

        System.out.println("The largest of given three numbers is " + max);

        scanner.close();
    }
}

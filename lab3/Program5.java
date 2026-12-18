// Write a program that prompts the user to enter three numbers.Find the largest number.[C]i.using if-else ii.without suing if-else

import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a,b,c, max1, max2;
        System.out.print("Enter three numbers : ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        // using if-else
        if (a>b && a>c) {
            max1 = a;
        }
        else {
            if (b>c) {
                max1 = b;
            }
            else {
                max1 = c;
            }
        }


        // without using if-else
        max2 = (a>b && a>c) ? a : ((b>c) ? b : c);
        System.out.println("The largest of given three numbers is " + max1);
        System.out.println("The largest of given three numbers is " + max2);

        sc.close();
    }
}

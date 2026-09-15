package lab4;

import java.util.Scanner;

public class Program3 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        int a, b, c;
        System.out.print("Enter three numbers : ");
        a = scanner.nextInt();
        b = scanner.nextInt();
        c = scanner.nextInt();

        Program3 max = new Program3();
        int res = max.findMax(a,b,c);

        System.out.println("Maximum of the given three numbers is " + res);
        
        scanner.close();
    }
    public int findMax(int a, int b, int c) {
        return (a > b) ? ((a > c) ? (a) : (c)) : ((b > c) ? (b) : (c));
    }
}

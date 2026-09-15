package lab4;

import java.util.Scanner;

public class Program4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int n;

        System.out.print("Enter any number : ");
        n = scanner.nextInt();

        Program4 num = new Program4();
        num.isPrime(n);
        
        scanner.close();
    }

    public void isPrime(int n) {
        int i, flag = 1;
        for (i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                flag = 0;
                break;
            }
        }
        if (flag == 1) {
            System.out.println(n + " is a prime number");
        } else {
            System.out.println(n + " is not a prime number");
        }
    }
}

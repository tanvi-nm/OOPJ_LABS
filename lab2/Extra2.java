package lab2;

import java.util.Scanner;

public class Extra2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n,rem, sum=0;
        System.out.print("Enter any number : ");
        n = sc.nextInt();

        while (n > 9) {
            while (n > 0) {
                rem = n % 10;
                sum += rem * rem;
                n /= 10;
            }
            n = sum;
            sum = 0;
        }

        if (n==1 || n==7) {
            System.out.println("Happy Number");
        }
        else {
            System.out.println("Not a Happy Number");
        }
        sc.close();
    }
}

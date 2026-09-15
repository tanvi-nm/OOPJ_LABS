package lab6;
import java.util.Scanner;
public class StrongNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n,temp, sum=0;

        System.out.print("Enter n : ");
        n = sc.nextInt();
        temp = n;

        while (temp > 0) {
            sum += factorial(temp%10);
            temp /= 10;
        }

        if (sum == n) {
            System.out.println(n + " is a strong number.");
        }
        else {
            System.out.println(n + " is not a strong number.");
        }

        sc.close();

    }
    static int factorial(int n) {
        switch(n) {
            case 0: case 1:  return 1;
            case 2: return 2;
            case 3: return 6;
            case 4: return 24;
            case 5: return 120;
            case 6: return 720;
            case 7: return 5040;
            case 8: return 40320;
            case 9: return 362880;
        }
        return 0;
    }
}

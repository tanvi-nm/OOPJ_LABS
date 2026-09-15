// BINARY TO DECIMAL
package lab3;
import java.util.Scanner;
public class Extra2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n, res;

        System.out.print("Enter number in binary : ");
        n = sc.nextInt();

        res = toDecimal(n,0,0);
        System.out.println("Number in decimal system is : " + res);

        sc.close();
    }
    static int toDecimal(int n, int b, int t) {
        if (n>0) {
            t += (n%10) * Math.pow(2,b);
            return toDecimal(n/10, b+1, t);
        }
        else {
            return t;
        }
    }
}

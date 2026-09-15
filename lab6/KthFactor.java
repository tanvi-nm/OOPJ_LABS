package lab6;
import java.util.Scanner;
public class KthFactor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n,k,i,count=0;
        System.out.print("Enter n and k : ");
        n = sc.nextInt();
        k = sc.nextInt();

        for (i=1; i<=n; i++) {
            if (n%i==0) {
                count++;
            }
            if (count == k) {
                break;
            }
        }
        System.out.println(i);

        sc.close();
    }
}
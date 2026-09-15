package lab6;
import java.util.Scanner;
public class SeriesSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int i,j,n,sum=0,ans=0;
        System.out.print("Enter number : ");
        n = sc.nextInt();

        for (i=1; i<=n; i++) {
            for (j=1; j<=i; j++) {
                sum += j;
            }
            ans += Math.pow(sum,i);
            sum = 0;
        }
        
        System.out.println("Series sum is : " + ans);

        sc.close();
    }
}

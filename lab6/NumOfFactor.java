package lab6;
import java.util.Scanner;
public class NumOfFactor {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int k,i,j,count=0, ans;

        System.out.print("Enter the number of factors: ");
        k = sc.nextInt();

        for (i=1;;i++) {
            for (j=1; j<=i; j++) {
                if (i%j==0) {
                    count++;
                }
            }
            if (count == k) {
                ans = i;
                break;
            }
            count=0;
        }

        System.out.println("Smallest number with " + k + " factors is " + ans);

        sc.close();
    }
}

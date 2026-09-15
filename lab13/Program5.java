package lab13;
import java.util.*;

class RowSum extends Thread {
    int[] nums;
    RowSum(int[] nums) {
        this.nums = nums;
        start();
    }
    public void run() {

    }
}

public class Program5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] A = new int[m][n];

        int i,j;

        for (i=0; i<m; i++) {
            for (j=0; j<n; j++) {
                A[i][j] = sc.nextInt();
            }
        }


        sc.close();
    }
}

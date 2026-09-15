package lab2;
public class Extra1 {
    public static void main(String[] args) {
        int i,j,n=4,num1=0,temp;

        for (i=1; i<=n; i++) {
            temp = i;
            for (j=1; j<=i; j++) {
                if (j == 2) {
                    num1 = n-1;
                }
                temp += num1;
                System.out.print(temp + " ");
                num1--;
            }
            num1 = 0;
            System.out.println();
        }
    }
}

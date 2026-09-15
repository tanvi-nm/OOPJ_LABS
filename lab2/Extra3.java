package lab2;

public class Extra3 {
    public static void main(String[] args) {
        int n=15,k=1,x=3,chocolates,wrappers,total=0, newChocolates;

        chocolates = n/k;
        wrappers = chocolates;
        total = chocolates;

        while (wrappers >= x) {
            newChocolates = wrappers/x;
            total += newChocolates;
            wrappers = newChocolates + wrappers%x;
        }

        System.out.println(total);
    }
}
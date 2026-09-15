package lab6;
import java.util.Scanner;
class Account {
    int accNum;
    String accType;
    double balance;

    void set(int accNum, String accType, double balance) {
        this.accNum = accNum;
        this.accType = accType;
        this.balance = balance;
    }

    String get() {
        return ("Account Number : " + accNum + ", Account Type : " + accType + ", Balance : " + balance);
    }
}
public class Program3 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Account a1 = new Account();
        Account a2 = new Account();

        System.out.println("For the first account, enter number, type and balance : ");
        a1.set(sc.nextInt(), sc.next(), sc.nextDouble());

        System.out.println("For the second account, enter number, type and balance : ");
        a2.set(sc.nextInt(), sc.next(), sc.nextDouble());

        System.out.println("For first account, " + a1.get());
        System.out.println("For second account, " + a2.get());

        sc.close();
    }
}

// Program6

import java.util.Scanner;

class Account {
    private int accNum;
    private double balance;

    public void setter(int accNum, double balance) {
        this.accNum = accNum;
        this.balance = balance;
    }

    public void getter() {
        System.out.println("Account number: " + accNum);
        System.out.println("Balance: " + balance);
    }
}

public class Program6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account a = new Account();
        System.out.println("Enter account number and balance: ");
        a.setter(sc.nextInt(), sc.nextDouble());

        // a.getter();

        // System.out.println(a.accNum);
        // System.out.println(a.balance);

        sc.close();
    }
}
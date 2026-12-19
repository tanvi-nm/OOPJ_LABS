// Program3

import java.util.Scanner;

class Account {
    int accNum;
    String accType;
    double balance;

    void setter(int accNum, String accType, double balance) {
        this.accNum = accNum;
        this.accType = accType;
        this.balance = balance;
    }

    String getter() {
        return ("Account Number : " + accNum + ", Account Type : " + accType + ", Balance : " + balance);
    }
}


public class BankDemo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        Account s1 = new Account();
        Account s2 = new Account();
        Account s3 = new Account();

        System.out.println("For the first account, enter number, type and balance : ");
        s1.setter(sc.nextInt(), sc.next(), sc.nextDouble());

        System.out.println("For the second account, enter number, type and balance : ");
        s2.setter(sc.nextInt(), sc.next(), sc.nextDouble());

        System.out.println("For the third account, enter number, type and balance : ");
        s3.setter(sc.nextInt(), sc.next(), sc.nextDouble());

        System.out.println("For first account, " + s1.getter());
        System.out.println("For second account, " + s2.getter());
        System.out.println("For third account, " + s3.getter());

        sc.close();
    }
}
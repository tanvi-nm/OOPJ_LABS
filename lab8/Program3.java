// Program3

import java.util.Scanner;

class BankAccount {
    int accountNo;
    double balance;
    static String bankName;
    static double interestRate;

    static void setter(String name, double rate) {
        bankName = name;
        interestRate = rate;
    }

    static void getter() {
        System.out.println("Name of bank : " + bankName);
        System.out.println("Interest Rate : " + interestRate);
    }

    BankAccount(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNo);
        System.out.println("Balance : " + balance);
        System.out.println("Bank : " + bankName);
        System.out.println("Interest : " + interestRate);
    }
}

public class Program3 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        BankAccount.setter("SBI", 1.2);
        BankAccount.getter();
        
        System.out.print("Enter acc number & balance : ");
        BankAccount b1 = new BankAccount(sc.nextInt(), sc.nextDouble());

        System.out.print("Enter acc number & balance : ");
        BankAccount b2 = new BankAccount(sc.nextInt(), sc.nextDouble());

        System.out.print("Enter acc number & balance : ");
        BankAccount b3 = new BankAccount(sc.nextInt(), sc.nextDouble());

        System.out.println("For b1 : ");
        b1.display();

        System.out.println("For b2 : ");
        b2.display();

        System.out.println("For b3 : ");
        b3.display();

        sc.close();
    }
}

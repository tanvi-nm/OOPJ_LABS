package lab10;
abstract class BankAccount {
    abstract void deposit(double amt);
    abstract void withdraw(double amt);
}
class SavingsAccount extends BankAccount {
    int accNo;
    double balance;

    SavingsAccount (int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amt) {
        this.balance += amt;
        System.out.println("Amount has been deposited");
        dispBalance();
    }

    void withdraw(double amt) {
        if (this.balance - amt > 0) {
            this.balance -= amt;
            System.out.println("Withdrawing amount...");
            dispBalance();
        }
        else {
            System.out.println("Not enough balance!");
        }
    }

    void dispBalance() {
        System.out.println("Available balance : " + balance);
    }
}

class CurrentAccount extends BankAccount {
    int accNo;
    double balance;

    CurrentAccount (int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void deposit(double amt) {
        this.balance += amt;
        System.out.println("Amount has been deposited");
        dispBalance();
    }

    void withdraw(double amt) {
        if (this.balance - amt > 0) {
            this.balance -= amt;
            System.out.println("Withdrawing amount...");
            dispBalance();
        }
        else {
            System.out.println("Not enough balance!");
        }
    }

    void dispBalance() {
        System.out.println("Available balance : " + balance);
    }
}
public class Program2 {
    public static void main(String[] args) {
        
        SavingsAccount s1 = new SavingsAccount(1001, 50000);
        CurrentAccount c1 = new CurrentAccount(1002, 200000);

        s1.deposit(20000);
        s1.withdraw(10000);

        c1.deposit(10000);
        c1.withdraw(500000);
    }
}

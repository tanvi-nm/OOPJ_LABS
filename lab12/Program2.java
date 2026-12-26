package lab12;

class InSufficientFundException extends Exception {
    InSufficientFundException(String msg) {
        super(msg);
    }
}

class Account {
    int accNo;
    double balance;

    Account(int accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    void displayBalance() {
        System.out.println("Available balance : " + balance);
    }

    void deposit(double amt) {
        balance += amt;
        displayBalance();
    } 

    void withdraw(double amt) throws InSufficientFundException {
        if ((balance-amt) < 1000) {
            throw new InSufficientFundException("Insufficient balance after withdrawl detected! Cannot withdraw!");
        }
        balance -= amt;
        displayBalance();
    }
}

public class Program2 {
    public static void main(String[] args) throws InSufficientFundException {
        Account a1 = new Account(1001, 3000);
        a1.deposit(500);
        a1.withdraw(5000);
    }
}

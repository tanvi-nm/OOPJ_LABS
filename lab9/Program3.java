class Payment {
    public void processPayment() {
        System.out.println("No details found");
    }
}

class CreditCard extends Payment {
    public void processPayment() {
        System.out.println("Paying via credit card");
    }
}

class UPI extends Payment {
    public void processPayment() {
        System.out.println("Paying via UPI");
    }
}

class NetBanking extends Payment {
    public void processPayment() {
        System.out.println("Paying via Net Banking");
    }
}

public class Program3 {
    public static void main(String[] args) {
        CreditCard c1 = new CreditCard();
        UPI u1 = new UPI();
        NetBanking n1 = new NetBanking();

        c1.processPayment();
        u1.processPayment();
        n1.processPayment();
    }
}
package lab13;

class PrintOddNumbers extends Thread {

    public void run() {
        for (int i=1; i<=20; i+=2) {
            System.out.println("Odd number: " + i);
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println("Odd number thread interrupted ! " + e.toString());
            }
        }
    }
}

class PrintEvenNumbers extends Thread {

    public void run() {
        for (int i=2; i<=20; i+=2) {
            System.out.println("Even number: " + i);
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println("Even number thread interrupted ! " + e.toString());
            }
        }
    }
}

public class Program3 {
    public static void main(String[] args) {
        PrintOddNumbers o1 = new PrintOddNumbers();
        PrintEvenNumbers e1 = new PrintEvenNumbers();

        o1.start();

        try {
            o1.join();
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        e1.start();

    }
}

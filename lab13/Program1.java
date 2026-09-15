package lab13;

class UsingThread extends Thread {
    UsingThread() {
        start();
    }
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println("Using Thread class " + i);
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println("First thread interrupted " + e.toString());
            }
        }
    }
}

class UsingInterface implements Runnable {
    Thread t;
    UsingInterface() {
        t = new Thread(this);
        t.start();
    }
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println("Using runnable interface " + i);
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println("Second thread interrupted " + e.toString());
            }
        }
    }
}

public class Program1 {
    public static void main(String[] args) {
        Thread t = new Thread();
        UsingThread u1 = new UsingThread();
        UsingInterface u2 = new UsingInterface();
    }
}

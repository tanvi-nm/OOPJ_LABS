package lab13;

class GoodMorning implements Runnable {
    Thread t;
    GoodMorning() {
        t = new Thread(this);
        t.start();
    }
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println("Good Morning! " + i);
            try {
                Thread.sleep(1000);
            }
            catch (InterruptedException e) {
                System.out.println("Good Morning thread interrupted ! " + e.toString());
            }
        }
    }
}

class GoodAfternoon implements Runnable {
    Thread t;
    GoodAfternoon() {
        t = new Thread(this);
        t.start();
    }
    public void run() {
        for (int i=1; i<=5; i++) {
            System.out.println("Good Afternoon! " + i);
            try {
                Thread.sleep(3000);
            }
            catch (InterruptedException e) {
                System.out.println("Good Afternoon thread interrupted ! " + e.toString());
            }
        }
    }
}

public class Program2 {
    public static void main(String[] args) {
        Thread t = new Thread();
        GoodMorning g1 = new GoodMorning();
        GoodAfternoon a1 = new GoodAfternoon();
    }
}

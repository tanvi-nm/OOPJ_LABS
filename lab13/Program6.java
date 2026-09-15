package lab13;

class Product {
    int item;
    boolean isProducing = false;

    synchronized public void produce(int item) {
        while (isProducing) {
            try {
                wait();
            } catch (InterruptedException ie) {
                System.out.println(ie.toString());
            }
        }
        this.item = item;
        isProducing = true;
        System.out.println("Produced item : " + item);
        notify();
    }

    synchronized public int consume() {
        while (!isProducing) {
            try {
                wait();
            } catch (InterruptedException ie) {
                System.out.println(ie.toString());
            }
        }
        isProducing = false;
        System.out.println("Consumed item : " + item);
        notify();
        return item;
    }

}

class Producer extends Thread {
    Product p;

    Producer(Product p) {
        this.p = p;
        start();
    }

    public void run() {
        for (int i = 0; i <= 5; i++) {
            p.produce(i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Producer interrupted " + e.toString());
            }
        }
    }
}

class Consumer extends Thread {
    Product p;

    Consumer(Product p) {
        this.p = p;
        start();
    }

    public void run() {
        for (int i = 0; i <= 5; i++) {
            int g = p.consume();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Consumer interrupted " + e.toString());
            }
        }
    }
}

public class Program6 {
    public static void main(String[] args) {

        Product p = new Product();
        Producer p1 = new Producer(p);
        Consumer c1 = new Consumer(p);

    }
}

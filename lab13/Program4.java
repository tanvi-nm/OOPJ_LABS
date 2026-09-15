package lab13;

import java.util.*;

class GenerateNumbers extends Thread {
    GenerateNumbers() {
        start();
    }

    public void run() {
        while (true) {
            int i = (int)(Math.random()*100);
            if (i%2==0) {
                PrintSquare ps = new PrintSquare(i);
                ps.start();
            }
            else {
                PrintCube pc = new PrintCube(i);
                pc.start();
            }
            try {
                Thread.sleep(1000);
            } catch(InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
}

class PrintSquare extends Thread {
    int n;
    PrintSquare(int n) {
        this.n = n;
        
    }
    public void run() {
        System.out.println(n*n);
    }
}

class PrintCube extends Thread {
    int n;
    PrintCube(int n) {
        this.n = n;
    }
    public void run() {
        System.out.println(n*n*n);
    }
}

public class Program4 {
    public static void main(String[] args) {

        GenerateNumbers g = new GenerateNumbers();
    }
}

// Program2

import java.util.Scanner;

class Objects {
    int a;
    static int numOfObjs;

    static {
        numOfObjs = 0;
    }

    Objects(int a) {
        this.a = a;
        numOfObjs++;
    }
    
    static void getter() {
        System.out.println("Number of objects = " + numOfObjs);
    }
}

public class Program2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Objects o1 = new Objects(sc.nextInt());
        Objects o2 = new Objects(sc.nextInt());

        Objects.getter();

        sc.close();
    }
}

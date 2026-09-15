package lab12;

import java.util.*;

class AgeException extends Exception {
    AgeException(String msg) {
        super(msg);
    }
}

public class Program3 {
    public static void main(String[] args) throws AgeException{
        Scanner sc = new Scanner(System.in);

        int age = Integer.parseInt(args[0]);

        if (age < 18) {
            throw new AgeException("Age less than 18!");
        }
        else {
            System.out.println("Eligible");
        }
        sc.close();
    }
}

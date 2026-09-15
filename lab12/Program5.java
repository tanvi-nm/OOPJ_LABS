package lab12;

import java.util.*;

class outOfRangeException extends Exception {
    outOfRangeException(String msg) {
        super(msg);
    }
}

public class Program5 {
    public static void main(String[] args) throws outOfRangeException {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number between 10 - 50 : ");
        int n = sc.nextInt();

        try {
            if (n >= 10 && n <= 50) {
                System.out.println(n*n);
            }
            else {
                throw new outOfRangeException("Number out of specified range");
            }
        } catch (outOfRangeException e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
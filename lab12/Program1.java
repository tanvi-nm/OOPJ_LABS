package lab12;

public class Program1 {
    public static void main(String[] args) {
        
        int a = 1,b=0;
        int[] arr = new int[5];
        
        try {
            int ans = a/b;
        }
        catch (ArithmeticException ae) {
            System.out.println("Cannot divide by 0. " + ae.toString());
        }

        try {
            int getElement = arr[10];
        } 
        catch (ArrayIndexOutOfBoundsException aie) {
            System.out.println("Index out of bounds " + aie.toString());
        }
    }
}

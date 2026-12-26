import java.util.Scanner;

public class Program1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = 1, b = 0;
        int[] arr = new int[5];
        String str = "hello";
        
        try {
            int ans = a/b;
        }
        catch (ArithmeticException ae) {
            System.out.println("ArithmeticException");
            System.out.println("Cannot divide by 0. " + ae.toString());
            System.out.println();
        }

        try {
            int getElement = arr[10];
        } 
        catch (ArrayIndexOutOfBoundsException aie) {
            System.out.println("ArrayIndexOutOfBoundsException");
            System.out.println("Index out of bounds " + aie.toString());
            System.out.println();
        }

        try {
            System.out.print("Enter an integer number: ");
            int n = sc.nextInt();
        }
        catch (NumberFormatException ne) {
            System.out.println("NumberFormatException");
            System.out.println("Enter integer number only!" + ne.toString());
        }

        try {
            System.out.println(str.charAt(10));
        }
        catch (StringIndexOutOfBoundsException se) {
            System.out.println("StringIndexOutOfBoundsException!");
            System.out.println(se.toString());
        }

        try {
            
        }
        catch () {

        }

        sc.close();
    }
}
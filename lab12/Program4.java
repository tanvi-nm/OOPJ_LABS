package lab12;
import java.util.*;
public class Program4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter two integer numbers : ");
            int num1 = Integer.parseInt(sc.next());
            int num2 = Integer.parseInt(sc.next());
            double ans = num1 / num2;
            System.out.println("num1 / num2 = " + ans);
        }
        catch (NumberFormatException ne) {
            System.out.println("Enter integers only ! " + ne.toString());
        }
        catch (ArithmeticException ae) {
            System.out.println("Cannot divide by zero ! " + ae.toString());
        }

        sc.close();
    }
}

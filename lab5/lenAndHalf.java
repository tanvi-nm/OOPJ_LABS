package lab5;
import java.util.Scanner;
public class lenAndHalf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s, halfS;
        int len;

        System.out.print("Enter a string : ");
        s = sc.nextLine();

        len = s.length();
        System.out.println("length of string is " + len);

        halfS = s.substring(len/2);
        System.out.println("half of the entered string is : " + halfS);

        sc.close();
    }
}

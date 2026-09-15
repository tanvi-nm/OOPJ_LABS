package lab5;
import java.util.Scanner;
public class Program5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s;
        System.out.print("Enter string: ");
        s = sc.nextLine();

        Program5 string = new Program5();
        string.printStringPattern(s);

        sc.close();
    }
    public void printStringPattern(String s) {
        int i;
        for (i=0; i<=s.length(); i++) {
            System.out.println(s.substring(0,i));
        }
    }
}

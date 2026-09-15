package lab7;
import java.util.Scanner;

class CountVowels {
    String s;
    int aCount, eCount, iCount, oCount, uCount;
    void count() {

        Scanner sc = new Scanner(System.in);
        while (true) {

            System.out.print("Enter sentence : ");
            s = sc.nextLine();

            if (s.equals("quit")) {
                break;
            }

            int n = s.length();
            for (int i=0; i<n; i++) {
                switch (s.charAt(i)) {
                    case 'a' : case 'A' : aCount++; break;
                    case 'e' : case 'E' : eCount++; break;
                    case 'i' : case 'I' : iCount++; break;
                    case 'o' : case 'O' : oCount++; break;
                    case 'u' : case 'U' : uCount++;
                }
            }
        }
        System.out.println("count of 'a' : " + aCount);
        System.out.println("count of 'e' : " + eCount);
        System.out.println("count of 'i' : " + iCount);
        System.out.println("count of 'o' : " + oCount);
        System.out.println("count of 'u' : " + uCount);

        sc.close();
    }
}
public class Program3 {
    public static void main(String[] args) {
        
        CountVowels c = new CountVowels();
        c.count();
    }
}

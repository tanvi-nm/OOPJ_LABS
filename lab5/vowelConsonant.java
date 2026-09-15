package lab5;

import java.util.Scanner;

public class vowelConsonant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int i, vowels = 0, consonants = 0;

        System.out.print("Enter a string : ");
        String s = sc.nextLine().toUpperCase();

        for (i=0; i<s.length(); i++) {
            if(s.charAt(i)=='A' || s.charAt(i)=='E' || s.charAt(i)=='I' || s.charAt(i)=='O' || s.charAt(i)=='U') {
                vowels++;
            }
            else if (s.charAt(i) != ' ') {
                consonants++;
            }
        }

        System.out.println("Number of vowels : " + vowels);
        System.out.println("Number of consonants : " + consonants);

        sc.close();
    }
}
